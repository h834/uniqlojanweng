package j1;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import ws.g0;

/* compiled from: SimpleActor.kt */
@es.e(c = "androidx.datastore.core.SimpleActor$offer$2", f = "SimpleActor.kt", l = {122, 122}, m = "invokeSuspend")
/* loaded from: classes.dex */
public final class n extends es.j implements Function2<g0, cs.a<? super Unit>, Object> {

    /* renamed from: a, reason: collision with root package name */
    public Function2 f17573a;

    /* renamed from: b, reason: collision with root package name */
    public int f17574b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ o<Object> f17575c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(o<Object> oVar, cs.a<? super n> aVar) {
        super(2, aVar);
        this.f17575c = oVar;
    }

    @Override // es.a
    @NotNull
    public final cs.a<Unit> create(Object obj, @NotNull cs.a<?> aVar) {
        return new n(this.f17575c, aVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(g0 g0Var, cs.a<? super Unit> aVar) {
        return ((n) create(g0Var, aVar)).invokeSuspend(Unit.f21786a);
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:10:0x004e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x005a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0065  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x0058 -> B:6:0x005b). Please report as a decompilation issue!!! */
    @Override // es.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r7) {
        /*
            r6 = this;
            ds.a r0 = ds.a.COROUTINE_SUSPENDED
            int r1 = r6.f17574b
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L22
            if (r1 == r3) goto L19
            if (r1 != r2) goto L11
            yr.i.b(r7)
            r7 = r6
            goto L5b
        L11:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L19:
            kotlin.jvm.functions.Function2 r1 = r6.f17573a
            yr.i.b(r7)
            r4 = r1
            r1 = r7
            r7 = r6
            goto L4f
        L22:
            yr.i.b(r7)
            j1.o<java.lang.Object> r7 = r6.f17575c
            java.util.concurrent.atomic.AtomicInteger r7 = r7.f17579d
            int r7 = r7.get()
            if (r7 <= 0) goto L31
            r7 = r3
            goto L32
        L31:
            r7 = 0
        L32:
            if (r7 == 0) goto L68
            r7 = r6
        L35:
            j1.o<java.lang.Object> r1 = r7.f17575c
            ws.g0 r4 = r1.f17576a
            kotlin.coroutines.CoroutineContext r4 = r4.i()
            ws.r1.c(r4)
            kotlin.jvm.functions.Function2<T, cs.a<? super kotlin.Unit>, java.lang.Object> r4 = r1.f17577b
            r7.f17573a = r4
            r7.f17574b = r3
            ys.b r1 = r1.f17578c
            java.lang.Object r1 = r1.D(r7)
            if (r1 != r0) goto L4f
            return r0
        L4f:
            r5 = 0
            r7.f17573a = r5
            r7.f17574b = r2
            java.lang.Object r1 = r4.invoke(r1, r7)
            if (r1 != r0) goto L5b
            return r0
        L5b:
            j1.o<java.lang.Object> r1 = r7.f17575c
            java.util.concurrent.atomic.AtomicInteger r1 = r1.f17579d
            int r1 = r1.decrementAndGet()
            if (r1 != 0) goto L35
            kotlin.Unit r7 = kotlin.Unit.f21786a
            return r7
        L68:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "Check failed."
            java.lang.String r0 = r0.toString()
            r7.<init>(r0)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: j1.n.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
