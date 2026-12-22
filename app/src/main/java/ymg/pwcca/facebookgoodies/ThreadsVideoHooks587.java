package ymg.pwcca.facebookgoodies;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import de.robv.android.xposed.XC_MethodHook;
import de.robv.android.xposed.XposedBridge;

/** Reject only the native Threads promotion before Shorts items enter the pager. */
final class ThreadsVideoHooks587 {
    static void install(FacebookHostBindings loader, HostState state) {
        try {
            if (loader.is589() || loader.is590() || loader.is592()) installPagerItems(loader, state);
            else installResponse(loader, state);
        }
        catch (ReflectiveOperationException | RuntimeException | LinkageError failed) { state.failure("threads-video-response-install " + failed.getClass().getSimpleName() + ": " + failed.getMessage()); }
    }

    private static void installPagerItems(FacebookHostBindings loader, HostState state)
            throws ReflectiveOperationException {
        Class<?> itemType = loader.type("X.06Ue");
        Class<?> containerType = loader.type("X.05tK");
        Class<?> cardType = loader.type("X.05uz");
        Class<?> kind = loader.type("X.04tY");
        verifyKind(kind);
        Field container = loader.field(itemType, "A01");
        if (container.getType() != containerType) throw new NoSuchFieldException("Reels midcard payload changed");
        container.setAccessible(true);
        Method payload = method(loader, containerType, "DM3", cardType);
        Method type = method(loader, cardType, "CUj", kind);
        for (Method entry : pagerEntries(loader)) {
            int itemArgument = Modifier.isStatic(entry.getModifiers()) ? 1 : 0;
            XposedBridge.hookMethod(entry, new XC_MethodHook() {
                @Override protected void beforeHookedMethod(MethodHookParam param) {
                    if (!state.options.content.threads
                            || !(param.args[itemArgument] instanceof Collection<?> source)) return;
                    List<?> items = source instanceof List<?> list ? list : new ArrayList<>(source);
                    List<?> kept = FilterPolicy.partition(items,
                            item -> matchesPagerItem(item, itemType, container, payload, type));
                    if (kept == items) return;
                    param.args[itemArgument] = kept;
                    int removed = items.size() - kept.size();
                    state.threads.addAndGet(removed);
                    state.threadsVideo.addAndGet(removed);
                }
            });
            state.hooks.incrementAndGet();
            state.contentHooks.incrementAndGet();
        }
    }

    private static List<Method> pagerEntries(FacebookHostBindings loader) throws ReflectiveOperationException {
        if (loader.is590() || loader.is592()) {
            Class<?> store = loader.type("X.06DB");
            return List.of(
                    method(loader, store, "A01", Integer.class, store, Collection.class, List.class, java.util.Map.class),
                    method(loader, store, "A05", boolean.class, store, Collection.class, List.class, java.util.Map.class),
                    method(loader, store, "A0G", boolean.class, Collection.class));
        }
        return List.of(method(loader, loader.type("X.064T"), "A03", List.class, List.class,
                loader.type("kotlin.jvm.functions.Function0")));
    }

    private static boolean matchesPagerItem(Object item, Class<?> itemType, Field container,
                                            Method payload, Method type) {
        if (!itemType.isInstance(item)) return false;
        try {
            return ThreadsMidcardPolicy.matchesContainer(container.get(item), payload, type);
        } catch (IllegalAccessException | RuntimeException failed) {
            return false;
        }
    }

    private static void installResponse(FacebookHostBindings loader,HostState state) throws ReflectiveOperationException {
        Class<?> edge=loader.type("X.055L");
        Class<?> node=loader.type("X.07ed");
        Class<?> item=loader.type("X.07gR");
        Class<?> container=loader.type("X.05tK");
        Class<?> card=loader.type("X.05uz");
        Class<?> kind=loader.type("X.04tY");
        verifyKind(kind);
        Method unwrap=method(loader, edge,"Ekk",node),value=method(loader, node,"AOs",item);
        Method midcard=method(loader, item,"AP7",container),payload=method(loader, container,"DM3",card),type=method(loader, card,"CUj",kind);
        Class<?> responseOwner=loader.type("X.055a");
        Method response=method(loader, responseOwner,"Cuo",List.class,Object.class);
        Method copy=loader.type("com.google.common.collect.ImmutableList").getMethod("copyOf",Iterable.class);
        XposedBridge.hookMethod(response,new XC_MethodHook(){
            @Override protected void afterHookedMethod(MethodHookParam param) {
                if(!state.options.content.threads || param.hasThrowable() || !(param.getResult() instanceof List))return;
                List<?> source=(List<?>)param.getResult();
                List<?> kept=ThreadsMidcardPolicy.filter(source,true,entry->matchesEdge(entry,edge,unwrap,value,midcard,payload,type));
                if(kept==source)return;
                try {
                    // Preserve cached originals and the host's immutable collection type.
                    Object replacement=copy.invoke(null,kept);
                    if(!(replacement instanceof List))return;
                    param.setResult(replacement);
                    int removed=source.size()-kept.size();
                    state.threads.addAndGet(removed);state.threadsVideo.addAndGet(removed);
                } catch(ReflectiveOperationException | RuntimeException failed) { state.failure("threads-video-list-rebuild"); }
            }
        });
        state.hooks.incrementAndGet();state.contentHooks.incrementAndGet();
    }

    private static boolean matchesEdge(Object entry,Class<?> edge,Method unwrap,Method value,Method midcard,Method payload,Method type) {
        if(!edge.isInstance(entry))return false;
        try {
            Object node=unwrap.invoke(entry);
            return node!=null && ThreadsMidcardPolicy.matches(value.invoke(node),midcard,payload,type);
        } catch(ReflectiveOperationException | RuntimeException failed) { return false; }
    }

    private static void verifyKind(Class<?> kind) throws NoSuchFieldException {
        if(!kind.isEnum())throw new NoSuchFieldException("Midcard enum contract mismatch");
        // Check enum identity at installation; no ordinal is hard-coded.
        for(Object value:kind.getEnumConstants())if("THREADS_MIDCARD".equals(((Enum<?>)value).name()))return;
        throw new NoSuchFieldException("Threads midcard type missing");
    }

    private static Method method(FacebookHostBindings loader, Class<?> owner,String name,Class<?> result,Class<?>... parameters) throws NoSuchMethodException {
        Method method=loader.method(owner, name,parameters);
        if(method.getReturnType()!=result)throw new NoSuchMethodException("Threads video return contract mismatch");
        method.setAccessible(true);return method;
    }
}
