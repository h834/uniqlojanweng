package ws;

import bt.m;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlinx.coroutines.CompletionHandlerException;
import kotlinx.coroutines.JobCancellationException;
import kotlinx.coroutines.TimeoutCancellationException;
import org.jetbrains.annotations.NotNull;
import ws.o1;

/* compiled from: JobSupport.kt */
/* loaded from: classes2.dex */
public class t1 implements o1, s, d2 {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public static final AtomicReferenceFieldUpdater f34974a = AtomicReferenceFieldUpdater.newUpdater(t1.class, Object.class, "_state");

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public static final AtomicReferenceFieldUpdater f34975b = AtomicReferenceFieldUpdater.newUpdater(t1.class, Object.class, "_parentHandle");
    private volatile Object _parentHandle;
    private volatile Object _state;

    /* compiled from: JobSupport.kt */
    /* loaded from: classes2.dex */
    public static final class a<T> extends m<T> {

        /* renamed from: q, reason: collision with root package name */
        @NotNull
        public final t1 f34976q;

        public a(@NotNull cs.a<? super T> aVar, @NotNull t1 t1Var) {
            super(1, aVar);
            this.f34976q = t1Var;
        }

        @Override // ws.m
        @NotNull
        public final Throwable r(@NotNull t1 t1Var) {
            Throwable c10;
            Object F = this.f34976q.F();
            if ((F instanceof c) && (c10 = ((c) F).c()) != null) {
                return c10;
            }
            if (F instanceof w) {
                return ((w) F).f35005a;
            }
            return t1Var.getCancellationException();
        }

        @Override // ws.m
        @NotNull
        public final String z() {
            return "AwaitContinuation";
        }
    }

    /* compiled from: JobSupport.kt */
    /* loaded from: classes2.dex */
    public static final class b extends s1 {

        /* renamed from: e, reason: collision with root package name */
        @NotNull
        public final t1 f34977e;

        /* renamed from: f, reason: collision with root package name */
        @NotNull
        public final c f34978f;

        /* renamed from: i, reason: collision with root package name */
        @NotNull
        public final r f34979i;

        /* renamed from: p, reason: collision with root package name */
        public final Object f34980p;

        public b(@NotNull t1 t1Var, @NotNull c cVar, @NotNull r rVar, Object obj) {
            this.f34977e = t1Var;
            this.f34978f = cVar;
            this.f34979i = rVar;
            this.f34980p = obj;
        }

        @Override // kotlin.jvm.functions.Function1
        public final /* bridge */ /* synthetic */ Unit invoke(Throwable th2) {
            l(th2);
            return Unit.f21786a;
        }

        @Override // ws.y
        public final void l(Throwable th2) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = t1.f34974a;
            t1 t1Var = this.f34977e;
            t1Var.getClass();
            r N = t1.N(this.f34979i);
            c cVar = this.f34978f;
            Object obj = this.f34980p;
            if (N == null || !t1Var.W(cVar, N, obj)) {
                t1Var.q(t1Var.z(cVar, obj));
            }
        }
    }

    /* compiled from: JobSupport.kt */
    /* loaded from: classes2.dex */
    public static final class c implements j1 {

        /* renamed from: b, reason: collision with root package name */
        @NotNull
        public static final AtomicIntegerFieldUpdater f34981b = AtomicIntegerFieldUpdater.newUpdater(c.class, "_isCompleting");

        /* renamed from: c, reason: collision with root package name */
        @NotNull
        public static final AtomicReferenceFieldUpdater f34982c = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "_rootCause");

        /* renamed from: d, reason: collision with root package name */
        @NotNull
        public static final AtomicReferenceFieldUpdater f34983d = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "_exceptionsHolder");
        private volatile Object _exceptionsHolder;
        private volatile int _isCompleting = 0;
        private volatile Object _rootCause;

        /* renamed from: a, reason: collision with root package name */
        @NotNull
        public final a2 f34984a;

        public c(@NotNull a2 a2Var, Throwable th2) {
            this.f34984a = a2Var;
            this._rootCause = th2;
        }

        public final void a(@NotNull Throwable th2) {
            Throwable c10 = c();
            if (c10 == null) {
                f34982c.set(this, th2);
                return;
            }
            if (th2 == c10) {
                return;
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f34983d;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == null) {
                atomicReferenceFieldUpdater.set(this, th2);
                return;
            }
            if (obj instanceof Throwable) {
                if (th2 == obj) {
                    return;
                }
                ArrayList arrayList = new ArrayList(4);
                arrayList.add(obj);
                arrayList.add(th2);
                atomicReferenceFieldUpdater.set(this, arrayList);
                return;
            }
            if (obj instanceof ArrayList) {
                ((ArrayList) obj).add(th2);
            } else {
                throw new IllegalStateException(("State is " + obj).toString());
            }
        }

        @Override // ws.j1
        @NotNull
        public final a2 b() {
            return this.f34984a;
        }

        public final Throwable c() {
            return (Throwable) f34982c.get(this);
        }

        public final boolean d() {
            if (c() != null) {
                return true;
            }
            return false;
        }

        public final boolean e() {
            if (f34981b.get(this) != 0) {
                return true;
            }
            return false;
        }

        @NotNull
        public final ArrayList f(Throwable th2) {
            ArrayList arrayList;
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f34983d;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == null) {
                arrayList = new ArrayList(4);
            } else if (obj instanceof Throwable) {
                ArrayList arrayList2 = new ArrayList(4);
                arrayList2.add(obj);
                arrayList = arrayList2;
            } else if (obj instanceof ArrayList) {
                arrayList = (ArrayList) obj;
            } else {
                throw new IllegalStateException(("State is " + obj).toString());
            }
            Throwable c10 = c();
            if (c10 != null) {
                arrayList.add(0, c10);
            }
            if (th2 != null && !Intrinsics.a(th2, c10)) {
                arrayList.add(th2);
            }
            atomicReferenceFieldUpdater.set(this, w1.f35012e);
            return arrayList;
        }

        @Override // ws.j1
        public final boolean isActive() {
            if (c() == null) {
                return true;
            }
            return false;
        }

        @NotNull
        public final String toString() {
            return "Finishing[cancelling=" + d() + ", completing=" + e() + ", rootCause=" + c() + ", exceptions=" + f34983d.get(this) + ", list=" + this.f34984a + ']';
        }
    }

    /* compiled from: JobSupport.kt */
    /* loaded from: classes2.dex */
    public final class d extends s1 {

        /* renamed from: e, reason: collision with root package name */
        @NotNull
        public final et.f<?> f34985e;

        public d(@NotNull et.f<?> fVar) {
            this.f34985e = fVar;
        }

        @Override // kotlin.jvm.functions.Function1
        public final /* bridge */ /* synthetic */ Unit invoke(Throwable th2) {
            l(th2);
            return Unit.f21786a;
        }

        @Override // ws.y
        public final void l(Throwable th2) {
            t1 t1Var = t1.this;
            Object F = t1Var.F();
            if (!(F instanceof w)) {
                F = w1.a(F);
            }
            this.f34985e.d(t1Var, F);
        }
    }

    /* compiled from: JobSupport.kt */
    /* loaded from: classes2.dex */
    public final class e extends s1 {

        /* renamed from: e, reason: collision with root package name */
        @NotNull
        public final et.f<?> f34987e;

        public e(@NotNull et.f<?> fVar) {
            this.f34987e = fVar;
        }

        @Override // kotlin.jvm.functions.Function1
        public final /* bridge */ /* synthetic */ Unit invoke(Throwable th2) {
            l(th2);
            return Unit.f21786a;
        }

        @Override // ws.y
        public final void l(Throwable th2) {
            this.f34987e.d(t1.this, Unit.f21786a);
        }
    }

    /* compiled from: LockFreeLinkedList.kt */
    /* loaded from: classes2.dex */
    public static final class f extends m.a {

        /* renamed from: d, reason: collision with root package name */
        public final /* synthetic */ t1 f34989d;

        /* renamed from: e, reason: collision with root package name */
        public final /* synthetic */ Object f34990e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(bt.m mVar, t1 t1Var, Object obj) {
            super(mVar);
            this.f34989d = t1Var;
            this.f34990e = obj;
        }

        @Override // bt.b
        public final bt.y c(Object obj) {
            boolean z10;
            if (this.f34989d.F() == this.f34990e) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                return null;
            }
            return bt.d.f6963b;
        }
    }

    /* compiled from: JobSupport.kt */
    @es.e(c = "kotlinx.coroutines.JobSupport$children$1", f = "JobSupport.kt", l = {956, 958}, m = "invokeSuspend")
    /* loaded from: classes2.dex */
    public static final class g extends es.i implements Function2<us.g<? super o1>, cs.a<? super Unit>, Object> {

        /* renamed from: b, reason: collision with root package name */
        public bt.l f34991b;

        /* renamed from: c, reason: collision with root package name */
        public bt.m f34992c;

        /* renamed from: d, reason: collision with root package name */
        public int f34993d;

        /* renamed from: e, reason: collision with root package name */
        public /* synthetic */ Object f34994e;

        /* renamed from: f, reason: collision with root package name */
        public final /* synthetic */ t1 f34995f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(cs.a aVar, t1 t1Var) {
            super(aVar);
            this.f34995f = t1Var;
        }

        @Override // es.a
        @NotNull
        public final cs.a<Unit> create(Object obj, @NotNull cs.a<?> aVar) {
            g gVar = new g(aVar, this.f34995f);
            gVar.f34994e = obj;
            return gVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(us.g<? super o1> gVar, cs.a<? super Unit> aVar) {
            return ((g) create(gVar, aVar)).invokeSuspend(Unit.f21786a);
        }

        /* JADX WARN: Removed duplicated region for block: B:9:0x0065  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0067 -> B:6:0x007d). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x007a -> B:6:0x007d). Please report as a decompilation issue!!! */
        @Override // es.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(@NotNull Object obj) {
            a2 b9;
            us.g gVar;
            g gVar2;
            bt.l lVar;
            bt.m mVar;
            ds.a aVar = ds.a.COROUTINE_SUSPENDED;
            int i10 = this.f34993d;
            if (i10 != 0) {
                if (i10 != 1) {
                    if (i10 == 2) {
                        mVar = this.f34992c;
                        lVar = this.f34991b;
                        gVar = (us.g) this.f34994e;
                        yr.i.b(obj);
                        gVar2 = this;
                        mVar = mVar.h();
                        if (!Intrinsics.a(mVar, lVar)) {
                            if (mVar instanceof r) {
                                gVar2.f34994e = gVar;
                                gVar2.f34991b = lVar;
                                gVar2.f34992c = mVar;
                                gVar2.f34993d = 2;
                                if (gVar.a(((r) mVar).f34968e, gVar2) == aVar) {
                                    return aVar;
                                }
                            }
                            mVar = mVar.h();
                            if (!Intrinsics.a(mVar, lVar)) {
                            }
                        }
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    yr.i.b(obj);
                }
            } else {
                yr.i.b(obj);
                us.g gVar3 = (us.g) this.f34994e;
                Object F = this.f34995f.F();
                if (F instanceof r) {
                    s sVar = ((r) F).f34968e;
                    this.f34993d = 1;
                    if (gVar3.a(sVar, this) == aVar) {
                        return aVar;
                    }
                } else if ((F instanceof j1) && (b9 = ((j1) F).b()) != null) {
                    Object g4 = b9.g();
                    Intrinsics.d(g4, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
                    bt.m mVar2 = (bt.m) g4;
                    gVar = gVar3;
                    gVar2 = this;
                    lVar = b9;
                    mVar = mVar2;
                    if (!Intrinsics.a(mVar, lVar)) {
                    }
                }
            }
            return Unit.f21786a;
        }
    }

    /* compiled from: JobSupport.kt */
    /* loaded from: classes2.dex */
    public /* synthetic */ class h extends ms.i implements ls.n<t1, et.f<?>, Object, Unit> {

        /* renamed from: q, reason: collision with root package name */
        public static final h f34996q = new h();

        public h() {
            super(3, t1.class, "registerSelectForOnJoin", "registerSelectForOnJoin(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);
        }

        @Override // ls.n
        public final Unit a(t1 t1Var, et.f<?> fVar, Object obj) {
            boolean z10;
            t1 t1Var2 = t1Var;
            et.f<?> fVar2 = fVar;
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = t1.f34974a;
            while (true) {
                Object F = t1Var2.F();
                if (!(F instanceof j1)) {
                    z10 = false;
                    break;
                }
                if (t1Var2.S(F) >= 0) {
                    z10 = true;
                    break;
                }
            }
            if (!z10) {
                fVar2.f(Unit.f21786a);
            } else {
                fVar2.b(t1Var2.invokeOnCompletion(new e(fVar2)));
            }
            return Unit.f21786a;
        }
    }

    public t1(boolean z10) {
        b1 b1Var;
        if (z10) {
            b1Var = w1.f35014g;
        } else {
            b1Var = w1.f35013f;
        }
        this._state = b1Var;
    }

    public static r N(bt.m mVar) {
        while (mVar.k()) {
            mVar = mVar.i();
        }
        while (true) {
            mVar = mVar.h();
            if (!mVar.k()) {
                if (mVar instanceof r) {
                    return (r) mVar;
                }
                if (mVar instanceof a2) {
                    return null;
                }
            }
        }
    }

    public static String T(Object obj) {
        if (obj instanceof c) {
            c cVar = (c) obj;
            if (cVar.d()) {
                return "Cancelling";
            }
            if (cVar.e()) {
                return "Completing";
            }
        } else if (obj instanceof j1) {
            if (!((j1) obj).isActive()) {
                return "New";
            }
        } else {
            if (obj instanceof w) {
                return "Cancelled";
            }
            return "Completed";
        }
        return "Active";
    }

    public static CancellationException U(t1 t1Var, Throwable th2) {
        CancellationException cancellationException;
        t1Var.getClass();
        if (th2 instanceof CancellationException) {
            cancellationException = (CancellationException) th2;
        } else {
            cancellationException = null;
        }
        if (cancellationException == null) {
            return new JobCancellationException(t1Var.v(), th2, t1Var);
        }
        return cancellationException;
    }

    public final Object A() {
        Object F = F();
        if (!(F instanceof j1)) {
            if (!(F instanceof w)) {
                return w1.a(F);
            }
            throw ((w) F).f35005a;
        }
        throw new IllegalStateException("This job has not completed yet".toString());
    }

    public final Throwable B(c cVar, ArrayList arrayList) {
        Object obj;
        boolean z10;
        Object obj2 = null;
        if (arrayList.isEmpty()) {
            if (!cVar.d()) {
                return null;
            }
            return new JobCancellationException(v(), null, this);
        }
        Iterator it = arrayList.iterator();
        while (true) {
            if (it.hasNext()) {
                obj = it.next();
                if (!(((Throwable) obj) instanceof CancellationException)) {
                    break;
                }
            } else {
                obj = null;
                break;
            }
        }
        Throwable th2 = (Throwable) obj;
        if (th2 != null) {
            return th2;
        }
        Throwable th3 = (Throwable) arrayList.get(0);
        if (th3 instanceof TimeoutCancellationException) {
            Iterator it2 = arrayList.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Object next = it2.next();
                Throwable th4 = (Throwable) next;
                if (th4 != th3 && (th4 instanceof TimeoutCancellationException)) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (z10) {
                    obj2 = next;
                    break;
                }
            }
            Throwable th5 = (Throwable) obj2;
            if (th5 != null) {
                return th5;
            }
        }
        return th3;
    }

    public boolean C() {
        return true;
    }

    public boolean D() {
        return this instanceof u;
    }

    public final a2 E(j1 j1Var) {
        a2 b9 = j1Var.b();
        if (b9 == null) {
            if (j1Var instanceof b1) {
                return new a2();
            }
            if (j1Var instanceof s1) {
                R((s1) j1Var);
                return null;
            }
            throw new IllegalStateException(("State should have list: " + j1Var).toString());
        }
        return b9;
    }

    public final Object F() {
        while (true) {
            Object obj = f34974a.get(this);
            if (!(obj instanceof bt.s)) {
                return obj;
            }
            ((bt.s) obj).a(this);
        }
    }

    public boolean G(@NotNull Throwable th2) {
        return false;
    }

    public final void I(o1 o1Var) {
        b2 b2Var = b2.f34897a;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f34975b;
        if (o1Var == null) {
            atomicReferenceFieldUpdater.set(this, b2Var);
            return;
        }
        o1Var.start();
        q attachChild = o1Var.attachChild(this);
        atomicReferenceFieldUpdater.set(this, attachChild);
        if (isCompleted()) {
            attachChild.dispose();
            atomicReferenceFieldUpdater.set(this, b2Var);
        }
    }

    public boolean J() {
        return this instanceof ws.f;
    }

    public final boolean K(Object obj) {
        Object V;
        do {
            V = V(F(), obj);
            if (V == w1.f35008a) {
                return false;
            }
            if (V == w1.f35009b) {
                return true;
            }
        } while (V == w1.f35010c);
        return true;
    }

    public final Object L(Object obj) {
        Object V;
        w wVar;
        do {
            V = V(F(), obj);
            if (V == w1.f35008a) {
                String str = "Job " + this + " is already complete or completing, but is being completed with " + obj;
                Throwable th2 = null;
                if (obj instanceof w) {
                    wVar = (w) obj;
                } else {
                    wVar = null;
                }
                if (wVar != null) {
                    th2 = wVar.f35005a;
                }
                throw new IllegalStateException(str, th2);
            }
        } while (V == w1.f35010c);
        return V;
    }

    @NotNull
    public String M() {
        return getClass().getSimpleName();
    }

    public final void O(a2 a2Var, Throwable th2) {
        Object g4 = a2Var.g();
        Intrinsics.d(g4, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
        CompletionHandlerException completionHandlerException = null;
        for (bt.m mVar = (bt.m) g4; !Intrinsics.a(mVar, a2Var); mVar = mVar.h()) {
            if (mVar instanceof p1) {
                s1 s1Var = (s1) mVar;
                try {
                    s1Var.l(th2);
                } catch (Throwable th3) {
                    if (completionHandlerException != null) {
                        yr.a.a(completionHandlerException, th3);
                    } else {
                        completionHandlerException = new CompletionHandlerException("Exception in completion handler " + s1Var + " for " + this, th3);
                        Unit unit = Unit.f21786a;
                    }
                }
            }
        }
        if (completionHandlerException != null) {
            H(completionHandlerException);
        }
        u(th2);
    }

    public final void R(s1 s1Var) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        boolean z10;
        a2 a2Var = new a2();
        s1Var.getClass();
        bt.m.f6988b.lazySet(a2Var, s1Var);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = bt.m.f6987a;
        atomicReferenceFieldUpdater2.lazySet(a2Var, s1Var);
        while (true) {
            if (s1Var.g() != s1Var) {
                break;
            }
            while (true) {
                if (atomicReferenceFieldUpdater2.compareAndSet(s1Var, s1Var, a2Var)) {
                    z10 = true;
                    break;
                } else if (atomicReferenceFieldUpdater2.get(s1Var) != s1Var) {
                    z10 = false;
                    break;
                }
            }
            if (z10) {
                a2Var.f(s1Var);
                break;
            }
        }
        bt.m h10 = s1Var.h();
        do {
            atomicReferenceFieldUpdater = f34974a;
            if (atomicReferenceFieldUpdater.compareAndSet(this, s1Var, h10)) {
                return;
            }
        } while (atomicReferenceFieldUpdater.get(this) == s1Var);
    }

    public final int S(Object obj) {
        boolean z10 = obj instanceof b1;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f34974a;
        boolean z11 = false;
        if (z10) {
            if (((b1) obj).f34896a) {
                return 0;
            }
            b1 b1Var = w1.f35014g;
            while (true) {
                if (atomicReferenceFieldUpdater.compareAndSet(this, obj, b1Var)) {
                    z11 = true;
                    break;
                }
                if (atomicReferenceFieldUpdater.get(this) != obj) {
                    break;
                }
            }
            if (!z11) {
                return -1;
            }
            Q();
            return 1;
        }
        if (!(obj instanceof i1)) {
            return 0;
        }
        a2 a2Var = ((i1) obj).f34943a;
        while (true) {
            if (atomicReferenceFieldUpdater.compareAndSet(this, obj, a2Var)) {
                z11 = true;
                break;
            }
            if (atomicReferenceFieldUpdater.get(this) != obj) {
                break;
            }
        }
        if (!z11) {
            return -1;
        }
        Q();
        return 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7, types: [java.lang.Throwable, T] */
    public final Object V(Object obj, Object obj2) {
        Object obj3;
        boolean z10;
        c cVar;
        w wVar;
        r rVar;
        if (!(obj instanceof j1)) {
            return w1.f35008a;
        }
        boolean z11 = true;
        boolean z12 = false;
        if (((obj instanceof b1) || (obj instanceof s1)) && !(obj instanceof r) && !(obj2 instanceof w)) {
            j1 j1Var = (j1) obj;
            if (obj2 instanceof j1) {
                obj3 = new k1((j1) obj2);
            } else {
                obj3 = obj2;
            }
            while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f34974a;
                if (atomicReferenceFieldUpdater.compareAndSet(this, j1Var, obj3)) {
                    z10 = true;
                    break;
                }
                if (atomicReferenceFieldUpdater.get(this) != j1Var) {
                    z10 = false;
                    break;
                }
            }
            if (!z10) {
                z11 = false;
            } else {
                P(obj2);
                x(j1Var, obj2);
            }
            if (z11) {
                return obj2;
            }
            return w1.f35010c;
        }
        j1 j1Var2 = (j1) obj;
        a2 E = E(j1Var2);
        if (E == null) {
            return w1.f35010c;
        }
        r rVar2 = null;
        if (j1Var2 instanceof c) {
            cVar = (c) j1Var2;
        } else {
            cVar = null;
        }
        if (cVar == null) {
            cVar = new c(E, null);
        }
        ms.y yVar = new ms.y();
        synchronized (cVar) {
            if (cVar.e()) {
                return w1.f35008a;
            }
            c.f34981b.set(cVar, 1);
            if (cVar != j1Var2) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f34974a;
                while (true) {
                    if (atomicReferenceFieldUpdater2.compareAndSet(this, j1Var2, cVar)) {
                        z12 = true;
                        break;
                    }
                    if (atomicReferenceFieldUpdater2.get(this) != j1Var2) {
                        break;
                    }
                }
                if (!z12) {
                    return w1.f35010c;
                }
            }
            boolean d5 = cVar.d();
            if (obj2 instanceof w) {
                wVar = (w) obj2;
            } else {
                wVar = null;
            }
            if (wVar != null) {
                cVar.a(wVar.f35005a);
            }
            ?? c10 = Boolean.valueOf(true ^ d5).booleanValue() ? cVar.c() : 0;
            yVar.f23716a = c10;
            Unit unit = Unit.f21786a;
            if (c10 != 0) {
                O(E, c10);
            }
            if (j1Var2 instanceof r) {
                rVar = (r) j1Var2;
            } else {
                rVar = null;
            }
            if (rVar == null) {
                a2 b9 = j1Var2.b();
                if (b9 != null) {
                    rVar2 = N(b9);
                }
            } else {
                rVar2 = rVar;
            }
            if (rVar2 != null && W(cVar, rVar2, obj2)) {
                return w1.f35009b;
            }
            return z(cVar, obj2);
        }
    }

    public final boolean W(c cVar, r rVar, Object obj) {
        while (o1.a.a(rVar.f34968e, false, new b(this, cVar, rVar, obj), 1) == b2.f34897a) {
            rVar = N(rVar);
            if (rVar == null) {
                return false;
            }
        }
        return true;
    }

    @Override // ws.o1
    @NotNull
    public final q attachChild(@NotNull s sVar) {
        y0 a10 = o1.a.a(this, true, new r(sVar), 2);
        Intrinsics.d(a10, "null cannot be cast to non-null type kotlinx.coroutines.ChildHandle");
        return (q) a10;
    }

    @Override // ws.o1
    public final /* synthetic */ void cancel() {
        cancel((CancellationException) null);
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public final <R> R fold(R r10, @NotNull Function2<? super R, ? super CoroutineContext.Element, ? extends R> operation) {
        Intrinsics.checkNotNullParameter(operation, "operation");
        return operation.invoke(r10, this);
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public final <E extends CoroutineContext.Element> E get(@NotNull CoroutineContext.b<E> bVar) {
        return (E) CoroutineContext.Element.a.a(this, bVar);
    }

    @Override // ws.o1
    @NotNull
    public final CancellationException getCancellationException() {
        Object F = F();
        CancellationException cancellationException = null;
        if (F instanceof c) {
            Throwable c10 = ((c) F).c();
            if (c10 != null) {
                String concat = getClass().getSimpleName().concat(" is cancelling");
                if (c10 instanceof CancellationException) {
                    cancellationException = (CancellationException) c10;
                }
                if (cancellationException == null) {
                    if (concat == null) {
                        concat = v();
                    }
                    return new JobCancellationException(concat, c10, this);
                }
                return cancellationException;
            }
            throw new IllegalStateException(("Job is still new or active: " + this).toString());
        }
        if (!(F instanceof j1)) {
            if (F instanceof w) {
                return U(this, ((w) F).f35005a);
            }
            return new JobCancellationException(getClass().getSimpleName().concat(" has completed normally"), null, this);
        }
        throw new IllegalStateException(("Job is still new or active: " + this).toString());
    }

    @Override // ws.o1
    @NotNull
    public final Sequence<o1> getChildren() {
        g block = new g(null, this);
        Intrinsics.checkNotNullParameter(block, "block");
        return new us.h(block);
    }

    public final Throwable getCompletionExceptionOrNull() {
        w wVar;
        Object F = F();
        if (!(F instanceof j1)) {
            if (F instanceof w) {
                wVar = (w) F;
            } else {
                wVar = null;
            }
            if (wVar == null) {
                return null;
            }
            return wVar.f35005a;
        }
        throw new IllegalStateException("This job has not completed yet".toString());
    }

    @Override // kotlin.coroutines.CoroutineContext.Element
    @NotNull
    public final CoroutineContext.b<?> getKey() {
        return o1.b.f34963a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ws.o1
    @NotNull
    public final et.a getOnJoin() {
        h hVar = h.f34996q;
        ms.c0.b(3, hVar);
        return new et.b((t) this, hVar);
    }

    @Override // ws.o1
    public final o1 getParent() {
        q qVar = (q) f34975b.get(this);
        if (qVar != null) {
            return qVar.getParent();
        }
        return null;
    }

    @Override // ws.o1
    @NotNull
    public final y0 invokeOnCompletion(@NotNull Function1<? super Throwable, Unit> function1) {
        return invokeOnCompletion(false, true, function1);
    }

    @Override // ws.o1
    public boolean isActive() {
        Object F = F();
        if ((F instanceof j1) && ((j1) F).isActive()) {
            return true;
        }
        return false;
    }

    @Override // ws.o1
    public final boolean isCancelled() {
        Object F = F();
        if (!(F instanceof w) && (!(F instanceof c) || !((c) F).d())) {
            return false;
        }
        return true;
    }

    @Override // ws.o1
    public final boolean isCompleted() {
        return !(F() instanceof j1);
    }

    @Override // ws.o1
    public final Object join(@NotNull cs.a<? super Unit> frame) {
        boolean z10;
        while (true) {
            Object F = F();
            if (!(F instanceof j1)) {
                z10 = false;
                break;
            }
            if (S(F) >= 0) {
                z10 = true;
                break;
            }
        }
        if (!z10) {
            r1.c(frame.getContext());
            return Unit.f21786a;
        }
        m mVar = new m(1, ds.b.c(frame));
        mVar.t();
        mVar.v(new z0(invokeOnCompletion(new f2(mVar))));
        Object s10 = mVar.s();
        ds.a aVar = ds.a.COROUTINE_SUSPENDED;
        if (s10 == aVar) {
            Intrinsics.checkNotNullParameter(frame, "frame");
        }
        if (s10 != aVar) {
            s10 = Unit.f21786a;
        }
        if (s10 == aVar) {
            return s10;
        }
        return Unit.f21786a;
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    @NotNull
    public final CoroutineContext minusKey(@NotNull CoroutineContext.b<?> bVar) {
        return CoroutineContext.Element.a.b(this, bVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v11, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.lang.Throwable] */
    @Override // ws.d2
    @NotNull
    public final CancellationException n0() {
        CancellationException cancellationException;
        Object F = F();
        CancellationException cancellationException2 = null;
        if (F instanceof c) {
            cancellationException = ((c) F).c();
        } else if (F instanceof w) {
            cancellationException = ((w) F).f35005a;
        } else if (!(F instanceof j1)) {
            cancellationException = null;
        } else {
            throw new IllegalStateException(("Cannot be cancelling child in this state: " + F).toString());
        }
        if (cancellationException instanceof CancellationException) {
            cancellationException2 = cancellationException;
        }
        if (cancellationException2 == null) {
            return new JobCancellationException("Parent job is ".concat(T(F)), cancellationException, this);
        }
        return cancellationException2;
    }

    public final boolean p(Object obj, a2 a2Var, s1 s1Var) {
        boolean z10;
        char c10;
        f fVar = new f(s1Var, this, obj);
        do {
            bt.m i10 = a2Var.i();
            bt.m.f6988b.lazySet(s1Var, i10);
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = bt.m.f6987a;
            atomicReferenceFieldUpdater.lazySet(s1Var, a2Var);
            fVar.f6991c = a2Var;
            while (true) {
                if (atomicReferenceFieldUpdater.compareAndSet(i10, a2Var, fVar)) {
                    z10 = true;
                    break;
                }
                if (atomicReferenceFieldUpdater.get(i10) != a2Var) {
                    z10 = false;
                    break;
                }
            }
            if (!z10) {
                c10 = 0;
            } else if (fVar.a(i10) == null) {
                c10 = 1;
            } else {
                c10 = 2;
            }
            if (c10 == 1) {
                return true;
            }
        } while (c10 != 2);
        return false;
    }

    @Override // kotlin.coroutines.CoroutineContext
    @NotNull
    public final CoroutineContext plus(@NotNull CoroutineContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return CoroutineContext.a.a(this, context);
    }

    public final Object r(@NotNull cs.a<Object> frame) {
        Object F;
        do {
            F = F();
            if (!(F instanceof j1)) {
                if (!(F instanceof w)) {
                    return w1.a(F);
                }
                throw ((w) F).f35005a;
            }
        } while (S(F) < 0);
        a aVar = new a(ds.b.c(frame), this);
        aVar.t();
        aVar.v(new z0(invokeOnCompletion(new e2(aVar))));
        Object s10 = aVar.s();
        if (s10 == ds.a.COROUTINE_SUSPENDED) {
            Intrinsics.checkNotNullParameter(frame, "frame");
        }
        return s10;
    }

    /* JADX WARN: Code restructure failed: missing block: B:101:0x0111, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x0032, code lost:
    
        r0 = ws.w1.f35008a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0036, code lost:
    
        if (r0 != ws.w1.f35009b) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0038, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0020, code lost:
    
        r0 = V(r0, new ws.w(y(r10), false));
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x002f, code lost:
    
        if (r0 == ws.w1.f35010c) goto L95;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x003b, code lost:
    
        if (r0 != ws.w1.f35008a) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x003d, code lost:
    
        r0 = null;
        r1 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x003f, code lost:
    
        r4 = F();
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0045, code lost:
    
        if ((r4 instanceof ws.t1.c) == false) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0095, code lost:
    
        if ((r4 instanceof ws.j1) == false) goto L99;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0097, code lost:
    
        if (r1 != null) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0099, code lost:
    
        r1 = y(r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x009d, code lost:
    
        r5 = (ws.j1) r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:2:0x0008, code lost:
    
        if (D() != false) goto L4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00a4, code lost:
    
        if (r5.isActive() == false) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00d0, code lost:
    
        r5 = V(r4, new ws.w(r1, false));
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00db, code lost:
    
        if (r5 == ws.w1.f35008a) goto L101;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00df, code lost:
    
        if (r5 == ws.w1.f35010c) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00e1, code lost:
    
        r0 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:3:0x000a, code lost:
    
        r0 = F();
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00fa, code lost:
    
        throw new java.lang.IllegalStateException(("Cannot happen in " + r4).toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00a6, code lost:
    
        r6 = E(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00aa, code lost:
    
        if (r6 != null) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00ad, code lost:
    
        r7 = new ws.t1.c(r6, r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00b2, code lost:
    
        r4 = ws.t1.f34974a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00b8, code lost:
    
        if (r4.compareAndSet(r9, r5, r7) == false) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:4:0x0010, code lost:
    
        if ((r0 instanceof ws.j1) == false) goto L92;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00c0, code lost:
    
        if (r4.get(r9) == r5) goto L108;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00c2, code lost:
    
        r4 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00c3, code lost:
    
        if (r4 != false) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00c7, code lost:
    
        O(r6, r1);
        r4 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00cb, code lost:
    
        if (r4 == false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00cd, code lost:
    
        r10 = ws.w1.f35008a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00fd, code lost:
    
        r0 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00ba, code lost:
    
        r4 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00c5, code lost:
    
        r4 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00fb, code lost:
    
        r10 = ws.w1.f35011d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0047, code lost:
    
        monitor-enter(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0014, code lost:
    
        if ((r0 instanceof ws.t1.c) == false) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0053, code lost:
    
        if (ws.t1.c.f34983d.get((ws.t1.c) r4) != ws.w1.f35012e) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0055, code lost:
    
        r5 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0058, code lost:
    
        if (r5 == false) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x005a, code lost:
    
        r10 = ws.w1.f35011d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x005c, code lost:
    
        monitor-exit(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x005f, code lost:
    
        r5 = ((ws.t1.c) r4).d();
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0066, code lost:
    
        if (r10 != null) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0068, code lost:
    
        if (r5 != false) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0076, code lost:
    
        r10 = ((ws.t1.c) r4).c();
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x007f, code lost:
    
        if ((!r5) == false) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0081, code lost:
    
        r0 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0082, code lost:
    
        monitor-exit(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0083, code lost:
    
        if (r0 == null) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0085, code lost:
    
        O(((ws.t1.c) r4).f34984a, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x008c, code lost:
    
        r10 = ws.w1.f35008a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x006a, code lost:
    
        if (r1 != null) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x006c, code lost:
    
        r1 = y(r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x0070, code lost:
    
        ((ws.t1.c) r4).a(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0057, code lost:
    
        r5 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x001d, code lost:
    
        if (((ws.t1.c) r0).e() == false) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x0100, code lost:
    
        if (r0 != ws.w1.f35008a) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x0105, code lost:
    
        if (r0 != ws.w1.f35009b) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x010a, code lost:
    
        if (r0 != ws.w1.f35011d) goto L88;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x010d, code lost:
    
        q(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:?, code lost:
    
        return false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean s(Object obj) {
        Object obj2 = w1.f35008a;
    }

    @Override // ws.o1
    public final boolean start() {
        int S;
        do {
            S = S(F());
            if (S == 0) {
                return false;
            }
        } while (S != 1);
        return true;
    }

    public void t(@NotNull CancellationException cancellationException) {
        s(cancellationException);
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(M() + '{' + T(F()) + '}');
        sb2.append('@');
        sb2.append(k0.a(this));
        return sb2.toString();
    }

    public final boolean u(Throwable th2) {
        if (J()) {
            return true;
        }
        boolean z10 = th2 instanceof CancellationException;
        q qVar = (q) f34975b.get(this);
        if (qVar != null && qVar != b2.f34897a) {
            if (qVar.e(th2) || z10) {
                return true;
            }
            return false;
        }
        return z10;
    }

    @Override // ws.s
    public final void u0(@NotNull t1 t1Var) {
        s(t1Var);
    }

    @NotNull
    public String v() {
        return "Job was cancelled";
    }

    public boolean w(@NotNull Throwable th2) {
        if (th2 instanceof CancellationException) {
            return true;
        }
        if (s(th2) && C()) {
            return true;
        }
        return false;
    }

    public final void x(j1 j1Var, Object obj) {
        w wVar;
        Throwable th2;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f34975b;
        q qVar = (q) atomicReferenceFieldUpdater.get(this);
        if (qVar != null) {
            qVar.dispose();
            atomicReferenceFieldUpdater.set(this, b2.f34897a);
        }
        CompletionHandlerException completionHandlerException = null;
        if (obj instanceof w) {
            wVar = (w) obj;
        } else {
            wVar = null;
        }
        if (wVar != null) {
            th2 = wVar.f35005a;
        } else {
            th2 = null;
        }
        if (j1Var instanceof s1) {
            try {
                ((s1) j1Var).l(th2);
                return;
            } catch (Throwable th3) {
                H(new CompletionHandlerException("Exception in completion handler " + j1Var + " for " + this, th3));
                return;
            }
        }
        a2 b9 = j1Var.b();
        if (b9 != null) {
            Object g4 = b9.g();
            Intrinsics.d(g4, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
            for (bt.m mVar = (bt.m) g4; !Intrinsics.a(mVar, b9); mVar = mVar.h()) {
                if (mVar instanceof s1) {
                    s1 s1Var = (s1) mVar;
                    try {
                        s1Var.l(th2);
                    } catch (Throwable th4) {
                        if (completionHandlerException != null) {
                            yr.a.a(completionHandlerException, th4);
                        } else {
                            completionHandlerException = new CompletionHandlerException("Exception in completion handler " + s1Var + " for " + this, th4);
                            Unit unit = Unit.f21786a;
                        }
                    }
                }
            }
            if (completionHandlerException != null) {
                H(completionHandlerException);
            }
        }
    }

    public final Throwable y(Object obj) {
        boolean z10;
        if (obj == null) {
            z10 = true;
        } else {
            z10 = obj instanceof Throwable;
        }
        if (z10) {
            Throwable th2 = (Throwable) obj;
            if (th2 == null) {
                return new JobCancellationException(v(), null, this);
            }
            return th2;
        }
        Intrinsics.d(obj, "null cannot be cast to non-null type kotlinx.coroutines.ParentJob");
        return ((d2) obj).n0();
    }

    public final Object z(c cVar, Object obj) {
        w wVar;
        Throwable B;
        Object obj2;
        boolean z10;
        Throwable th2 = null;
        if (obj instanceof w) {
            wVar = (w) obj;
        } else {
            wVar = null;
        }
        if (wVar != null) {
            th2 = wVar.f35005a;
        }
        synchronized (cVar) {
            cVar.d();
            ArrayList<Throwable> f10 = cVar.f(th2);
            B = B(cVar, f10);
            if (B != null && f10.size() > 1) {
                Set newSetFromMap = Collections.newSetFromMap(new IdentityHashMap(f10.size()));
                for (Throwable th3 : f10) {
                    if (th3 != B && th3 != B && !(th3 instanceof CancellationException) && newSetFromMap.add(th3)) {
                        yr.a.a(B, th3);
                    }
                }
            }
        }
        if (B != null && B != th2) {
            obj = new w(B, false);
        }
        if (B != null) {
            if (!u(B) && !G(B)) {
                z10 = false;
            } else {
                z10 = true;
            }
            if (z10) {
                Intrinsics.d(obj, "null cannot be cast to non-null type kotlinx.coroutines.CompletedExceptionally");
                w.f35004b.compareAndSet((w) obj, 0, 1);
            }
        }
        P(obj);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f34974a;
        if (obj instanceof j1) {
            obj2 = new k1((j1) obj);
        } else {
            obj2 = obj;
        }
        while (!atomicReferenceFieldUpdater.compareAndSet(this, cVar, obj2) && atomicReferenceFieldUpdater.get(this) == cVar) {
        }
        x(cVar, obj);
        return obj;
    }

    @Override // ws.o1
    public final /* synthetic */ boolean cancel(Throwable th2) {
        CancellationException jobCancellationException;
        if (th2 != null) {
            jobCancellationException = U(this, th2);
        } else {
            jobCancellationException = new JobCancellationException(v(), null, this);
        }
        t(jobCancellationException);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v5, types: [ws.i1] */
    @Override // ws.o1
    @NotNull
    public final y0 invokeOnCompletion(boolean z10, boolean z11, @NotNull Function1<? super Throwable, Unit> function1) {
        s1 s1Var;
        boolean z12;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        Throwable th2;
        if (z10) {
            s1Var = function1 instanceof p1 ? (p1) function1 : null;
            if (s1Var == null) {
                s1Var = new m1(function1);
            }
        } else {
            s1Var = function1 instanceof s1 ? (s1) function1 : null;
            if (s1Var == null) {
                s1Var = new n1(function1);
            }
        }
        s1Var.f34972d = this;
        while (true) {
            Object F = F();
            if (F instanceof b1) {
                b1 b1Var = (b1) F;
                if (b1Var.f34896a) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f34974a;
                    while (true) {
                        if (atomicReferenceFieldUpdater2.compareAndSet(this, F, s1Var)) {
                            z12 = true;
                            break;
                        }
                        if (atomicReferenceFieldUpdater2.get(this) != F) {
                            z12 = false;
                            break;
                        }
                    }
                    if (z12) {
                        return s1Var;
                    }
                } else {
                    a2 a2Var = new a2();
                    if (!b1Var.f34896a) {
                        a2Var = new i1(a2Var);
                    }
                    do {
                        atomicReferenceFieldUpdater = f34974a;
                        if (atomicReferenceFieldUpdater.compareAndSet(this, b1Var, a2Var)) {
                            break;
                        }
                    } while (atomicReferenceFieldUpdater.get(this) == b1Var);
                }
            } else if (F instanceof j1) {
                a2 b9 = ((j1) F).b();
                if (b9 == null) {
                    Intrinsics.d(F, "null cannot be cast to non-null type kotlinx.coroutines.JobNode");
                    R((s1) F);
                } else {
                    y0 y0Var = b2.f34897a;
                    if (z10 && (F instanceof c)) {
                        synchronized (F) {
                            th2 = ((c) F).c();
                            if (th2 == null || ((function1 instanceof r) && !((c) F).e())) {
                                if (p(F, b9, s1Var)) {
                                    if (th2 == null) {
                                        return s1Var;
                                    }
                                    y0Var = s1Var;
                                }
                            }
                            Unit unit = Unit.f21786a;
                        }
                    } else {
                        th2 = null;
                    }
                    if (th2 != null) {
                        if (z11) {
                            function1.invoke(th2);
                        }
                        return y0Var;
                    }
                    if (p(F, b9, s1Var)) {
                        return s1Var;
                    }
                }
            } else {
                if (z11) {
                    w wVar = F instanceof w ? (w) F : null;
                    function1.invoke(wVar != null ? wVar.f35005a : null);
                }
                return b2.f34897a;
            }
        }
    }

    @Override // ws.o1
    @NotNull
    public final o1 plus(@NotNull o1 o1Var) {
        return o1Var;
    }

    @Override // ws.o1
    public void cancel(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new JobCancellationException(v(), null, this);
        }
        t(cancellationException);
    }

    public void Q() {
    }

    public void H(@NotNull CompletionHandlerException completionHandlerException) {
        throw completionHandlerException;
    }

    public void P(Object obj) {
    }

    public void q(Object obj) {
    }
}
