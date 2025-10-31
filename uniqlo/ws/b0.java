package ws;

import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;

/* compiled from: CoroutineContext.kt */
/* loaded from: classes2.dex */
public final class b0 {

    /* compiled from: CoroutineContext.kt */
    /* loaded from: classes2.dex */
    public static final class a extends ms.j implements Function2<CoroutineContext, CoroutineContext.Element, CoroutineContext> {

        /* renamed from: a, reason: collision with root package name */
        public static final a f34893a = new a();

        public a() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        public final CoroutineContext invoke(CoroutineContext coroutineContext, CoroutineContext.Element element) {
            CoroutineContext coroutineContext2 = coroutineContext;
            CoroutineContext.Element element2 = element;
            if (element2 instanceof a0) {
                return coroutineContext2.plus(((a0) element2).d0());
            }
            return coroutineContext2.plus(element2);
        }
    }

    /* compiled from: CoroutineContext.kt */
    /* loaded from: classes2.dex */
    public static final class b extends ms.j implements Function2<CoroutineContext, CoroutineContext.Element, CoroutineContext> {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ ms.y<CoroutineContext> f34894a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ boolean f34895b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(ms.y<CoroutineContext> yVar, boolean z10) {
            super(2);
            this.f34894a = yVar;
            this.f34895b = z10;
        }

        /* JADX WARN: Type inference failed for: r1v5, types: [T, kotlin.coroutines.CoroutineContext] */
        @Override // kotlin.jvm.functions.Function2
        public final CoroutineContext invoke(CoroutineContext coroutineContext, CoroutineContext.Element element) {
            CoroutineContext coroutineContext2 = coroutineContext;
            CoroutineContext.Element element2 = element;
            if (!(element2 instanceof a0)) {
                return coroutineContext2.plus(element2);
            }
            ms.y<CoroutineContext> yVar = this.f34894a;
            if (yVar.f23716a.get(element2.getKey()) == null) {
                a0 a0Var = (a0) element2;
                if (this.f34895b) {
                    a0Var = a0Var.d0();
                }
                return coroutineContext2.plus(a0Var);
            }
            yVar.f23716a = yVar.f23716a.minusKey(element2.getKey());
            return coroutineContext2.plus(((a0) element2).t0());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v4, types: [T, java.lang.Object] */
    public static final CoroutineContext a(CoroutineContext coroutineContext, CoroutineContext coroutineContext2, boolean z10) {
        Boolean bool = Boolean.FALSE;
        c0 c0Var = c0.f34905a;
        boolean booleanValue = ((Boolean) coroutineContext.fold(bool, c0Var)).booleanValue();
        boolean booleanValue2 = ((Boolean) coroutineContext2.fold(bool, c0Var)).booleanValue();
        if (!booleanValue && !booleanValue2) {
            return coroutineContext.plus(coroutineContext2);
        }
        ms.y yVar = new ms.y();
        yVar.f23716a = coroutineContext2;
        kotlin.coroutines.e eVar = kotlin.coroutines.e.f21798a;
        CoroutineContext coroutineContext3 = (CoroutineContext) coroutineContext.fold(eVar, new b(yVar, z10));
        if (booleanValue2) {
            yVar.f23716a = ((CoroutineContext) yVar.f23716a).fold(eVar, a.f34893a);
        }
        return coroutineContext3.plus((CoroutineContext) yVar.f23716a);
    }

    @NotNull
    public static final CoroutineContext b(@NotNull g0 g0Var, @NotNull CoroutineContext coroutineContext) {
        CoroutineContext a10 = a(g0Var.i(), coroutineContext, true);
        dt.c cVar = w0.f35006a;
        if (a10 != cVar && a10.get(kotlin.coroutines.d.f21796l) == null) {
            return a10.plus(cVar);
        }
        return a10;
    }

    public static final o2<?> c(@NotNull cs.a<?> aVar, @NotNull CoroutineContext coroutineContext, Object obj) {
        boolean z10;
        o2<?> o2Var = null;
        if (!(aVar instanceof es.d)) {
            return null;
        }
        if (coroutineContext.get(p2.f34966a) != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            return null;
        }
        es.d dVar = (es.d) aVar;
        while (true) {
            if ((dVar instanceof s0) || (dVar = dVar.getCallerFrame()) == null) {
                break;
            }
            if (dVar instanceof o2) {
                o2Var = (o2) dVar;
                break;
            }
        }
        if (o2Var != null) {
            o2Var.b0(coroutineContext, obj);
        }
        return o2Var;
    }
}
