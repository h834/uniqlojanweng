package j1;

import androidx.datastore.core.CorruptionException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.Serializable;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ws.g0;
import ws.r1;
import yr.h;

/* compiled from: SingleProcessDataStore.kt */
/* loaded from: classes.dex */
public final class p<T> implements j1.h<T> {

    /* renamed from: k, reason: collision with root package name */
    @NotNull
    public static final LinkedHashSet f17580k = new LinkedHashSet();

    /* renamed from: l, reason: collision with root package name */
    @NotNull
    public static final Object f17581l = new Object();

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final Function0<File> f17582a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final l<T> f17583b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final j1.a<T> f17584c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final g0 f17585d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final zs.q f17586e;

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final String f17587f;

    /* renamed from: g, reason: collision with root package name */
    @NotNull
    public final yr.d f17588g;

    @NotNull
    public final zs.s h;

    /* renamed from: i, reason: collision with root package name */
    public List<? extends Function2<? super j<T>, ? super cs.a<? super Unit>, ? extends Object>> f17589i;

    /* renamed from: j, reason: collision with root package name */
    @NotNull
    public final o<a<T>> f17590j;

    /* compiled from: SingleProcessDataStore.kt */
    /* loaded from: classes.dex */
    public static abstract class a<T> {

        /* compiled from: SingleProcessDataStore.kt */
        /* renamed from: j1.p$a$a, reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static final class C0250a<T> extends a<T> {

            /* renamed from: a, reason: collision with root package name */
            public final a0<T> f17591a;

            public C0250a(a0<T> a0Var) {
                this.f17591a = a0Var;
            }
        }

        /* compiled from: SingleProcessDataStore.kt */
        /* loaded from: classes.dex */
        public static final class b<T> extends a<T> {

            /* renamed from: a, reason: collision with root package name */
            @NotNull
            public final Function2<T, cs.a<? super T>, Object> f17592a;

            /* renamed from: b, reason: collision with root package name */
            @NotNull
            public final ws.t<T> f17593b;

            /* renamed from: c, reason: collision with root package name */
            public final a0<T> f17594c;

            /* renamed from: d, reason: collision with root package name */
            @NotNull
            public final CoroutineContext f17595d;

            public b(@NotNull Function2 transform, @NotNull ws.u ack, a0 a0Var, @NotNull CoroutineContext callerContext) {
                Intrinsics.checkNotNullParameter(transform, "transform");
                Intrinsics.checkNotNullParameter(ack, "ack");
                Intrinsics.checkNotNullParameter(callerContext, "callerContext");
                this.f17592a = transform;
                this.f17593b = ack;
                this.f17594c = a0Var;
                this.f17595d = callerContext;
            }
        }
    }

    /* compiled from: SingleProcessDataStore.kt */
    /* loaded from: classes.dex */
    public static final class b extends OutputStream {

        /* renamed from: a, reason: collision with root package name */
        @NotNull
        public final FileOutputStream f17596a;

        public b(@NotNull FileOutputStream fileOutputStream) {
            Intrinsics.checkNotNullParameter(fileOutputStream, "fileOutputStream");
            this.f17596a = fileOutputStream;
        }

        @Override // java.io.OutputStream, java.io.Flushable
        public final void flush() {
            this.f17596a.flush();
        }

        @Override // java.io.OutputStream
        public final void write(int i10) {
            this.f17596a.write(i10);
        }

        @Override // java.io.OutputStream
        public final void write(@NotNull byte[] b9) {
            Intrinsics.checkNotNullParameter(b9, "b");
            this.f17596a.write(b9);
        }

        @Override // java.io.OutputStream
        public final void write(@NotNull byte[] bytes, int i10, int i11) {
            Intrinsics.checkNotNullParameter(bytes, "bytes");
            this.f17596a.write(bytes, i10, i11);
        }

        @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
        }
    }

    /* compiled from: SingleProcessDataStore.kt */
    @es.e(c = "androidx.datastore.core.SingleProcessDataStore", f = "SingleProcessDataStore.kt", l = {322, 348, 505}, m = "readAndInit")
    /* loaded from: classes.dex */
    public static final class c extends es.c {

        /* renamed from: a, reason: collision with root package name */
        public p f17597a;

        /* renamed from: b, reason: collision with root package name */
        public Object f17598b;

        /* renamed from: c, reason: collision with root package name */
        public Serializable f17599c;

        /* renamed from: d, reason: collision with root package name */
        public Object f17600d;

        /* renamed from: e, reason: collision with root package name */
        public d f17601e;

        /* renamed from: f, reason: collision with root package name */
        public Iterator f17602f;

        /* renamed from: i, reason: collision with root package name */
        public /* synthetic */ Object f17603i;

        /* renamed from: p, reason: collision with root package name */
        public final /* synthetic */ p<T> f17604p;

        /* renamed from: q, reason: collision with root package name */
        public int f17605q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(p<T> pVar, cs.a<? super c> aVar) {
            super(aVar);
            this.f17604p = pVar;
        }

        @Override // es.a
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f17603i = obj;
            this.f17605q |= Integer.MIN_VALUE;
            LinkedHashSet linkedHashSet = p.f17580k;
            return this.f17604p.e(this);
        }
    }

    /* compiled from: SingleProcessDataStore.kt */
    /* loaded from: classes.dex */
    public static final class d implements j<T> {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ ft.a f17606a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ ms.v f17607b;

        /* renamed from: c, reason: collision with root package name */
        public final /* synthetic */ ms.y<T> f17608c;

        /* renamed from: d, reason: collision with root package name */
        public final /* synthetic */ p<T> f17609d;

        public d(ft.a aVar, ms.v vVar, ms.y<T> yVar, p<T> pVar) {
            this.f17606a = aVar;
            this.f17607b = vVar;
            this.f17608c = yVar;
            this.f17609d = pVar;
        }

        /* JADX WARN: Removed duplicated region for block: B:31:0x00b3 A[Catch: all -> 0x0054, TRY_LEAVE, TryCatch #1 {all -> 0x0054, blocks: (B:28:0x0050, B:29:0x00ab, B:31:0x00b3), top: B:27:0x0050 }] */
        /* JADX WARN: Removed duplicated region for block: B:36:0x00c9  */
        /* JADX WARN: Removed duplicated region for block: B:43:0x0093 A[Catch: all -> 0x00d4, TRY_LEAVE, TryCatch #0 {all -> 0x00d4, blocks: (B:41:0x008f, B:43:0x0093, B:47:0x00d6, B:48:0x00dd), top: B:40:0x008f }] */
        /* JADX WARN: Removed duplicated region for block: B:47:0x00d6 A[Catch: all -> 0x00d4, TRY_ENTER, TryCatch #0 {all -> 0x00d4, blocks: (B:41:0x008f, B:43:0x0093, B:47:0x00d6, B:48:0x00dd), top: B:40:0x008f }] */
        /* JADX WARN: Removed duplicated region for block: B:50:0x006c  */
        /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
        @Override // j1.j
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object a(@NotNull j1.f fVar, @NotNull cs.a aVar) {
            x xVar;
            int i10;
            ft.a aVar2;
            ms.v vVar;
            ms.y<T> yVar;
            Function2 function2;
            p pVar;
            ft.a aVar3;
            p pVar2;
            ft.a aVar4;
            T t7;
            ms.y<T> yVar2;
            try {
                if (aVar instanceof x) {
                    xVar = (x) aVar;
                    int i11 = xVar.f17663p;
                    if ((i11 & Integer.MIN_VALUE) != 0) {
                        xVar.f17663p = i11 - Integer.MIN_VALUE;
                        Object obj = xVar.f17661f;
                        Object obj2 = ds.a.COROUTINE_SUSPENDED;
                        i10 = xVar.f17663p;
                        if (i10 == 0) {
                            if (i10 != 1) {
                                if (i10 != 2) {
                                    if (i10 == 3) {
                                        t7 = (T) xVar.f17658c;
                                        yVar2 = (ms.y) xVar.f17657b;
                                        aVar4 = (ft.a) xVar.f17656a;
                                        try {
                                            yr.i.b(obj);
                                            yVar2.f23716a = t7;
                                            yVar = yVar2;
                                            T t10 = yVar.f23716a;
                                            aVar4.b(null);
                                            return t10;
                                        } catch (Throwable th2) {
                                            th = th2;
                                            aVar2 = aVar4;
                                            aVar2.b(null);
                                            throw th;
                                        }
                                    }
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                p pVar3 = (p) xVar.f17658c;
                                yVar = (ms.y) xVar.f17657b;
                                aVar3 = (ft.a) xVar.f17656a;
                                try {
                                    yr.i.b(obj);
                                    pVar2 = pVar3;
                                    if (Intrinsics.a(obj, yVar.f23716a)) {
                                        xVar.f17656a = aVar3;
                                        xVar.f17657b = yVar;
                                        xVar.f17658c = obj;
                                        xVar.f17663p = 3;
                                        if (pVar2.k(obj, xVar) == obj2) {
                                            return obj2;
                                        }
                                        t7 = (T) obj;
                                        yVar2 = yVar;
                                        aVar4 = aVar3;
                                        yVar2.f23716a = t7;
                                        yVar = yVar2;
                                        T t102 = yVar.f23716a;
                                        aVar4.b(null);
                                        return t102;
                                    }
                                    aVar4 = aVar3;
                                    T t1022 = yVar.f23716a;
                                    aVar4.b(null);
                                    return t1022;
                                } catch (Throwable th3) {
                                    th = th3;
                                    aVar2 = aVar3;
                                    aVar2.b(null);
                                    throw th;
                                }
                            }
                            p pVar4 = xVar.f17660e;
                            yVar = xVar.f17659d;
                            vVar = (ms.v) xVar.f17658c;
                            ft.a aVar5 = (ft.a) xVar.f17657b;
                            function2 = (Function2) xVar.f17656a;
                            yr.i.b(obj);
                            aVar2 = aVar5;
                            pVar = pVar4;
                        } else {
                            yr.i.b(obj);
                            xVar.f17656a = fVar;
                            aVar2 = this.f17606a;
                            xVar.f17657b = aVar2;
                            ms.v vVar2 = this.f17607b;
                            xVar.f17658c = vVar2;
                            ms.y<T> yVar3 = this.f17608c;
                            xVar.f17659d = yVar3;
                            p pVar5 = this.f17609d;
                            xVar.f17660e = pVar5;
                            xVar.f17663p = 1;
                            if (aVar2.a(xVar) == obj2) {
                                return obj2;
                            }
                            vVar = vVar2;
                            yVar = yVar3;
                            function2 = fVar;
                            pVar = pVar5;
                        }
                        if (vVar.f23713a) {
                            T t11 = yVar.f23716a;
                            xVar.f17656a = aVar2;
                            xVar.f17657b = yVar;
                            xVar.f17658c = pVar;
                            xVar.f17659d = null;
                            xVar.f17660e = null;
                            xVar.f17663p = 2;
                            Object invoke = function2.invoke(t11, xVar);
                            if (invoke == obj2) {
                                return obj2;
                            }
                            aVar3 = aVar2;
                            obj = invoke;
                            pVar2 = pVar;
                            if (Intrinsics.a(obj, yVar.f23716a)) {
                            }
                        } else {
                            throw new IllegalStateException("InitializerApi.updateData should not be called after initialization is complete.");
                        }
                    }
                }
                if (vVar.f23713a) {
                }
            } catch (Throwable th4) {
                th = th4;
                aVar2.b(null);
                throw th;
            }
            xVar = new x(this, aVar);
            Object obj3 = xVar.f17661f;
            Object obj22 = ds.a.COROUTINE_SUSPENDED;
            i10 = xVar.f17663p;
            if (i10 == 0) {
            }
        }
    }

    /* compiled from: SingleProcessDataStore.kt */
    @es.e(c = "androidx.datastore.core.SingleProcessDataStore", f = "SingleProcessDataStore.kt", l = {302}, m = "readAndInitOrPropagateAndThrowFailure")
    /* loaded from: classes.dex */
    public static final class e extends es.c {

        /* renamed from: a, reason: collision with root package name */
        public p f17610a;

        /* renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f17611b;

        /* renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p<T> f17612c;

        /* renamed from: d, reason: collision with root package name */
        public int f17613d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(p<T> pVar, cs.a<? super e> aVar) {
            super(aVar);
            this.f17612c = pVar;
        }

        @Override // es.a
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f17611b = obj;
            this.f17613d |= Integer.MIN_VALUE;
            LinkedHashSet linkedHashSet = p.f17580k;
            return this.f17612c.f(this);
        }
    }

    /* compiled from: SingleProcessDataStore.kt */
    @es.e(c = "androidx.datastore.core.SingleProcessDataStore", f = "SingleProcessDataStore.kt", l = {311}, m = "readAndInitOrPropagateFailure")
    /* loaded from: classes.dex */
    public static final class f extends es.c {

        /* renamed from: a, reason: collision with root package name */
        public p f17614a;

        /* renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f17615b;

        /* renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p<T> f17616c;

        /* renamed from: d, reason: collision with root package name */
        public int f17617d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(p<T> pVar, cs.a<? super f> aVar) {
            super(aVar);
            this.f17616c = pVar;
        }

        @Override // es.a
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f17615b = obj;
            this.f17617d |= Integer.MIN_VALUE;
            LinkedHashSet linkedHashSet = p.f17580k;
            return this.f17616c.g(this);
        }
    }

    /* compiled from: SingleProcessDataStore.kt */
    @es.e(c = "androidx.datastore.core.SingleProcessDataStore", f = "SingleProcessDataStore.kt", l = {381}, m = "readData")
    /* loaded from: classes.dex */
    public static final class g extends es.c {

        /* renamed from: a, reason: collision with root package name */
        public p f17618a;

        /* renamed from: b, reason: collision with root package name */
        public FileInputStream f17619b;

        /* renamed from: c, reason: collision with root package name */
        public /* synthetic */ Object f17620c;

        /* renamed from: d, reason: collision with root package name */
        public final /* synthetic */ p<T> f17621d;

        /* renamed from: e, reason: collision with root package name */
        public int f17622e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(p<T> pVar, cs.a<? super g> aVar) {
            super(aVar);
            this.f17621d = pVar;
        }

        @Override // es.a
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f17620c = obj;
            this.f17622e |= Integer.MIN_VALUE;
            LinkedHashSet linkedHashSet = p.f17580k;
            return this.f17621d.h(this);
        }
    }

    /* compiled from: SingleProcessDataStore.kt */
    @es.e(c = "androidx.datastore.core.SingleProcessDataStore", f = "SingleProcessDataStore.kt", l = {359, 362, 365}, m = "readDataOrHandleCorruption")
    /* loaded from: classes.dex */
    public static final class h extends es.c {

        /* renamed from: a, reason: collision with root package name */
        public Object f17623a;

        /* renamed from: b, reason: collision with root package name */
        public Object f17624b;

        /* renamed from: c, reason: collision with root package name */
        public /* synthetic */ Object f17625c;

        /* renamed from: d, reason: collision with root package name */
        public final /* synthetic */ p<T> f17626d;

        /* renamed from: e, reason: collision with root package name */
        public int f17627e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(p<T> pVar, cs.a<? super h> aVar) {
            super(aVar);
            this.f17626d = pVar;
        }

        @Override // es.a
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f17625c = obj;
            this.f17627e |= Integer.MIN_VALUE;
            LinkedHashSet linkedHashSet = p.f17580k;
            return this.f17626d.i(this);
        }
    }

    /* compiled from: SingleProcessDataStore.kt */
    @es.e(c = "androidx.datastore.core.SingleProcessDataStore", f = "SingleProcessDataStore.kt", l = {426}, m = "writeData$datastore_core")
    /* loaded from: classes.dex */
    public static final class i extends es.c {

        /* renamed from: a, reason: collision with root package name */
        public p f17628a;

        /* renamed from: b, reason: collision with root package name */
        public File f17629b;

        /* renamed from: c, reason: collision with root package name */
        public FileOutputStream f17630c;

        /* renamed from: d, reason: collision with root package name */
        public FileOutputStream f17631d;

        /* renamed from: e, reason: collision with root package name */
        public /* synthetic */ Object f17632e;

        /* renamed from: f, reason: collision with root package name */
        public final /* synthetic */ p<T> f17633f;

        /* renamed from: i, reason: collision with root package name */
        public int f17634i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(p<T> pVar, cs.a<? super i> aVar) {
            super(aVar);
            this.f17633f = pVar;
        }

        @Override // es.a
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f17632e = obj;
            this.f17634i |= Integer.MIN_VALUE;
            return this.f17633f.k(null, this);
        }
    }

    public p(@NotNull m1.c produceFile, @NotNull List initTasksList, @NotNull j1.a corruptionHandler, @NotNull g0 scope) {
        m1.g serializer = m1.g.f23046a;
        Intrinsics.checkNotNullParameter(produceFile, "produceFile");
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        Intrinsics.checkNotNullParameter(initTasksList, "initTasksList");
        Intrinsics.checkNotNullParameter(corruptionHandler, "corruptionHandler");
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.f17582a = produceFile;
        this.f17583b = serializer;
        this.f17584c = corruptionHandler;
        this.f17585d = scope;
        this.f17586e = new zs.q(new t(this, null));
        this.f17587f = ".tmp";
        this.f17588g = yr.e.a(new v(this));
        Object obj = b0.f17549a;
        this.h = new zs.s(obj == null ? at.j.f6314a : obj);
        this.f17589i = zr.z.M(initTasksList);
        this.f17590j = new o<>(scope, new q(this), r.f17636a, new s(this, null));
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:1|(2:3|(7:5|6|7|(8:(1:(1:(2:12|13))(2:15|16))|36|37|22|23|(1:25)(1:28)|26|27)(4:38|39|40|(8:42|(2:44|45)|21|22|23|(0)(0)|26|27)(3:46|(1:48)(1:64)|(2:50|(2:52|(1:55)(1:54))(2:56|57))(2:58|(2:60|61)(2:62|63))))|17|18|(1:30)(7:20|21|22|23|(0)(0)|26|27)))|68|6|7|(0)(0)|17|18|(0)(0)|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00ab, code lost:
    
        r9 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00ac, code lost:
    
        r10 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x004a, code lost:
    
        r9 = th;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:30:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0026  */
    /* JADX WARN: Type inference failed for: r8v0, types: [j1.p, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v21 */
    /* JADX WARN: Type inference failed for: r8v22 */
    /* JADX WARN: Type inference failed for: r8v23 */
    /* JADX WARN: Type inference failed for: r8v3, types: [ws.t] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object c(p pVar, a.b bVar, cs.a aVar) {
        w wVar;
        ds.a aVar2;
        int i10;
        ?? r82;
        Throwable a10;
        ws.t<T> tVar;
        a0<T> a0Var;
        a.b bVar2;
        p pVar2;
        ws.t<T> tVar2;
        Object j10;
        Object j11;
        pVar.getClass();
        if (aVar instanceof w) {
            wVar = (w) aVar;
            int i11 = wVar.f17655f;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                wVar.f17655f = i11 - Integer.MIN_VALUE;
                Object obj = wVar.f17653d;
                aVar2 = ds.a.COROUTINE_SUSPENDED;
                i10 = wVar.f17655f;
                boolean z10 = true;
                if (i10 == 0) {
                    if (i10 != 1) {
                        if (i10 != 2) {
                            if (i10 != 3) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                        } else {
                            tVar2 = wVar.f17652c;
                            pVar2 = wVar.f17651b;
                            bVar2 = (a.b) wVar.f17650a;
                            yr.i.b(obj);
                        }
                    }
                    ws.t tVar3 = (ws.t) wVar.f17650a;
                    yr.i.b(obj);
                    pVar = tVar3;
                    h.a aVar3 = yr.h.f37737b;
                    r82 = pVar;
                    a10 = yr.h.a(obj);
                    if (a10 == null) {
                        r82.i0(obj);
                    } else {
                        r82.h0(a10);
                    }
                    return Unit.f21786a;
                }
                yr.i.b(obj);
                tVar = bVar.f17593b;
                try {
                    h.a aVar4 = yr.h.f37737b;
                    a0Var = (a0) pVar.h.b();
                } catch (Throwable th2) {
                    th = th2;
                    pVar = tVar;
                    h.a aVar5 = yr.h.f37737b;
                    obj = yr.i.a(th);
                    r82 = pVar;
                    a10 = yr.h.a(obj);
                    if (a10 == null) {
                    }
                    return Unit.f21786a;
                }
                if (a0Var instanceof j1.b) {
                    Function2<T, cs.a<? super T>, Object> function2 = bVar.f17592a;
                    CoroutineContext coroutineContext = bVar.f17595d;
                    wVar.f17650a = tVar;
                    wVar.f17655f = 1;
                    j10 = pVar.j(wVar, coroutineContext, function2);
                    if (j10 == aVar2) {
                        return aVar2;
                    }
                    ws.t<T> tVar4 = tVar;
                    obj = j10;
                    pVar = tVar4;
                    h.a aVar32 = yr.h.f37737b;
                    r82 = pVar;
                    a10 = yr.h.a(obj);
                    if (a10 == null) {
                    }
                    return Unit.f21786a;
                }
                if (!(a0Var instanceof k)) {
                    z10 = a0Var instanceof b0;
                }
                if (z10) {
                    if (a0Var == bVar.f17594c) {
                        wVar.f17650a = bVar;
                        wVar.f17651b = pVar;
                        wVar.f17652c = tVar;
                        wVar.f17655f = 2;
                        if (pVar.f(wVar) != aVar2) {
                            bVar2 = bVar;
                            pVar2 = pVar;
                            tVar2 = tVar;
                        } else {
                            return aVar2;
                        }
                    } else {
                        throw ((k) a0Var).f17569a;
                    }
                } else {
                    if (a0Var instanceof j1.i) {
                        throw ((j1.i) a0Var).f17568a;
                    }
                    throw new NoWhenBranchMatchedException();
                }
                Function2<T, cs.a<? super T>, Object> function22 = bVar2.f17592a;
                CoroutineContext coroutineContext2 = bVar2.f17595d;
                wVar.f17650a = tVar2;
                wVar.f17651b = null;
                wVar.f17652c = null;
                wVar.f17655f = 3;
                j11 = pVar2.j(wVar, coroutineContext2, function22);
                if (j11 == aVar2) {
                    tVar = tVar2;
                    j10 = j11;
                    ws.t<T> tVar42 = tVar;
                    obj = j10;
                    pVar = tVar42;
                    h.a aVar322 = yr.h.f37737b;
                    r82 = pVar;
                    a10 = yr.h.a(obj);
                    if (a10 == null) {
                    }
                    return Unit.f21786a;
                }
                return aVar2;
            }
        }
        wVar = new w(pVar, aVar);
        Object obj2 = wVar.f17653d;
        aVar2 = ds.a.COROUTINE_SUSPENDED;
        i10 = wVar.f17655f;
        boolean z102 = true;
        if (i10 == 0) {
        }
        Function2<T, cs.a<? super T>, Object> function222 = bVar2.f17592a;
        CoroutineContext coroutineContext22 = bVar2.f17595d;
        wVar.f17650a = tVar2;
        wVar.f17651b = null;
        wVar.f17652c = null;
        wVar.f17655f = 3;
        j11 = pVar2.j(wVar, coroutineContext22, function222);
        if (j11 == aVar2) {
        }
    }

    @Override // j1.h
    @NotNull
    public final zs.e<T> a() {
        return this.f17586e;
    }

    @Override // j1.h
    public final Object b(@NotNull Function2<? super T, ? super cs.a<? super T>, ? extends Object> function2, @NotNull cs.a<? super T> aVar) {
        ws.u a10 = r1.a();
        this.f17590j.a(new a.b(function2, a10, (a0) this.h.b(), aVar.getContext()));
        return a10.await(aVar);
    }

    public final File d() {
        return (File) this.f17588g.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0104 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(cs.a<? super Unit> aVar) {
        c cVar;
        ds.a aVar2;
        int i10;
        boolean z10;
        ms.y yVar;
        p<T> pVar;
        ft.a aVar3;
        ms.y yVar2;
        ms.v vVar;
        d dVar;
        List<? extends Function2<? super j<T>, ? super cs.a<? super Unit>, ? extends Object>> list;
        Iterator<T> it;
        ms.v vVar2;
        ms.y yVar3;
        ft.a aVar4;
        p<T> pVar2;
        T t7;
        if (aVar instanceof c) {
            cVar = (c) aVar;
            int i11 = cVar.f17605q;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                cVar.f17605q = i11 - Integer.MIN_VALUE;
                T t10 = (T) cVar.f17603i;
                aVar2 = ds.a.COROUTINE_SUSPENDED;
                i10 = cVar.f17605q;
                int i12 = 0;
                if (i10 == 0) {
                    if (i10 != 1) {
                        if (i10 != 2) {
                            if (i10 == 3) {
                                aVar4 = (ft.a) cVar.f17600d;
                                vVar2 = (ms.v) cVar.f17599c;
                                yVar3 = (ms.y) cVar.f17598b;
                                pVar2 = cVar.f17597a;
                                yr.i.b(t10);
                                try {
                                    vVar2.f23713a = true;
                                    Unit unit = Unit.f21786a;
                                    aVar4.b(null);
                                    zs.s sVar = pVar2.h;
                                    t7 = yVar3.f23716a;
                                    if (t7 != null) {
                                        i12 = t7.hashCode();
                                    }
                                    sVar.setValue(new j1.b(t7, i12));
                                    return Unit.f21786a;
                                } catch (Throwable th2) {
                                    aVar4.b(null);
                                    throw th2;
                                }
                            }
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        it = cVar.f17602f;
                        dVar = cVar.f17601e;
                        vVar = (ms.v) cVar.f17600d;
                        yVar2 = (ms.y) cVar.f17599c;
                        aVar3 = (ft.a) cVar.f17598b;
                        pVar = cVar.f17597a;
                        yr.i.b(t10);
                        while (it.hasNext()) {
                            Function2 function2 = (Function2) it.next();
                            cVar.f17597a = pVar;
                            cVar.f17598b = aVar3;
                            cVar.f17599c = yVar2;
                            cVar.f17600d = vVar;
                            cVar.f17601e = dVar;
                            cVar.f17602f = it;
                            cVar.f17605q = 2;
                            if (function2.invoke(dVar, cVar) == aVar2) {
                                return aVar2;
                            }
                        }
                        vVar2 = vVar;
                        pVar.f17589i = null;
                        cVar.f17597a = pVar;
                        cVar.f17598b = yVar2;
                        cVar.f17599c = vVar2;
                        cVar.f17600d = aVar3;
                        cVar.f17601e = null;
                        cVar.f17602f = null;
                        cVar.f17605q = 3;
                        if (aVar3.a(cVar) == aVar2) {
                            return aVar2;
                        }
                        yVar3 = yVar2;
                        aVar4 = aVar3;
                        pVar2 = pVar;
                        vVar2.f23713a = true;
                        Unit unit2 = Unit.f21786a;
                        aVar4.b(null);
                        zs.s sVar2 = pVar2.h;
                        t7 = yVar3.f23716a;
                        if (t7 != null) {
                        }
                        sVar2.setValue(new j1.b(t7, i12));
                        return Unit.f21786a;
                    }
                    yVar = (ms.y) cVar.f17600d;
                    ms.y yVar4 = (ms.y) cVar.f17599c;
                    ft.a aVar5 = (ft.a) cVar.f17598b;
                    p<T> pVar3 = cVar.f17597a;
                    yr.i.b(t10);
                    aVar3 = aVar5;
                    pVar = pVar3;
                    yVar2 = yVar4;
                } else {
                    yr.i.b(t10);
                    zs.s sVar3 = this.h;
                    if (!Intrinsics.a(sVar3.b(), b0.f17549a) && !(sVar3.b() instanceof k)) {
                        z10 = false;
                    } else {
                        z10 = true;
                    }
                    if (z10) {
                        ft.d dVar2 = new ft.d(false);
                        yVar = new ms.y();
                        cVar.f17597a = this;
                        cVar.f17598b = dVar2;
                        cVar.f17599c = yVar;
                        cVar.f17600d = yVar;
                        cVar.f17605q = 1;
                        Object i13 = i(cVar);
                        if (i13 == aVar2) {
                            return aVar2;
                        }
                        pVar = this;
                        aVar3 = dVar2;
                        yVar2 = yVar;
                        t10 = (T) i13;
                    } else {
                        throw new IllegalStateException("Check failed.".toString());
                    }
                }
                yVar.f23716a = t10;
                vVar = new ms.v();
                dVar = new d(aVar3, vVar, yVar2, pVar);
                list = pVar.f17589i;
                if (list != null) {
                    it = list.iterator();
                    while (it.hasNext()) {
                    }
                }
                vVar2 = vVar;
                pVar.f17589i = null;
                cVar.f17597a = pVar;
                cVar.f17598b = yVar2;
                cVar.f17599c = vVar2;
                cVar.f17600d = aVar3;
                cVar.f17601e = null;
                cVar.f17602f = null;
                cVar.f17605q = 3;
                if (aVar3.a(cVar) == aVar2) {
                }
            }
        }
        cVar = new c(this, aVar);
        T t102 = (T) cVar.f17603i;
        aVar2 = ds.a.COROUTINE_SUSPENDED;
        i10 = cVar.f17605q;
        int i122 = 0;
        if (i10 == 0) {
        }
        yVar.f23716a = t102;
        vVar = new ms.v();
        dVar = new d(aVar3, vVar, yVar2, pVar);
        list = pVar.f17589i;
        if (list != null) {
        }
        vVar2 = vVar;
        pVar.f17589i = null;
        cVar.f17597a = pVar;
        cVar.f17598b = yVar2;
        cVar.f17599c = vVar2;
        cVar.f17600d = aVar3;
        cVar.f17601e = null;
        cVar.f17602f = null;
        cVar.f17605q = 3;
        if (aVar3.a(cVar) == aVar2) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(cs.a<? super Unit> aVar) {
        e eVar;
        int i10;
        p<T> pVar;
        if (aVar instanceof e) {
            eVar = (e) aVar;
            int i11 = eVar.f17613d;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                eVar.f17613d = i11 - Integer.MIN_VALUE;
                Object obj = eVar.f17611b;
                ds.a aVar2 = ds.a.COROUTINE_SUSPENDED;
                i10 = eVar.f17613d;
                if (i10 == 0) {
                    if (i10 == 1) {
                        pVar = eVar.f17610a;
                        try {
                            yr.i.b(obj);
                        } catch (Throwable th2) {
                            th = th2;
                            pVar.h.setValue(new k(th));
                            throw th;
                        }
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    yr.i.b(obj);
                    try {
                        eVar.f17610a = this;
                        eVar.f17613d = 1;
                        if (e(eVar) == aVar2) {
                            return aVar2;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        pVar = this;
                        pVar.h.setValue(new k(th));
                        throw th;
                    }
                }
                return Unit.f21786a;
            }
        }
        eVar = new e(this, aVar);
        Object obj2 = eVar.f17611b;
        ds.a aVar22 = ds.a.COROUTINE_SUSPENDED;
        i10 = eVar.f17613d;
        if (i10 == 0) {
        }
        return Unit.f21786a;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(cs.a<? super Unit> aVar) {
        f fVar;
        int i10;
        p<T> pVar;
        if (aVar instanceof f) {
            fVar = (f) aVar;
            int i11 = fVar.f17617d;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                fVar.f17617d = i11 - Integer.MIN_VALUE;
                Object obj = fVar.f17615b;
                ds.a aVar2 = ds.a.COROUTINE_SUSPENDED;
                i10 = fVar.f17617d;
                if (i10 == 0) {
                    if (i10 == 1) {
                        pVar = fVar.f17614a;
                        try {
                            yr.i.b(obj);
                        } catch (Throwable th2) {
                            th = th2;
                            pVar.h.setValue(new k(th));
                            return Unit.f21786a;
                        }
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    yr.i.b(obj);
                    try {
                        fVar.f17614a = this;
                        fVar.f17617d = 1;
                        if (e(fVar) == aVar2) {
                            return aVar2;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        pVar = this;
                        pVar.h.setValue(new k(th));
                        return Unit.f21786a;
                    }
                }
                return Unit.f21786a;
            }
        }
        fVar = new f(this, aVar);
        Object obj2 = fVar.f17615b;
        ds.a aVar22 = ds.a.COROUTINE_SUSPENDED;
        i10 = fVar.f17617d;
        if (i10 == 0) {
        }
        return Unit.f21786a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0021  */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v12, types: [j1.p] */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v2, types: [j1.p$g] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4, types: [j1.p] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(cs.a<? super T> aVar) {
        ?? r02;
        int i10;
        FileInputStream fileInputStream;
        Throwable th2;
        try {
            if (aVar instanceof g) {
                g gVar = (g) aVar;
                int i11 = gVar.f17622e;
                if ((i11 & Integer.MIN_VALUE) != 0) {
                    gVar.f17622e = i11 - Integer.MIN_VALUE;
                    r02 = gVar;
                    Object obj = r02.f17620c;
                    ds.a aVar2 = ds.a.COROUTINE_SUSPENDED;
                    i10 = r02.f17622e;
                    if (i10 == 0) {
                        if (i10 == 1) {
                            fileInputStream = r02.f17619b;
                            r02 = r02.f17618a;
                            try {
                                yr.i.b(obj);
                            } catch (Throwable th3) {
                                th2 = th3;
                                try {
                                    throw th2;
                                } catch (Throwable th4) {
                                    aj.t.F(fileInputStream, th2);
                                    throw th4;
                                }
                            }
                        } else {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                    } else {
                        yr.i.b(obj);
                        try {
                            FileInputStream fileInputStream2 = new FileInputStream(d());
                            try {
                                l<T> lVar = this.f17583b;
                                r02.f17618a = this;
                                r02.f17619b = fileInputStream2;
                                r02.f17622e = 1;
                                m1.a c10 = lVar.c(fileInputStream2);
                                if (c10 == aVar2) {
                                    return aVar2;
                                }
                                fileInputStream = fileInputStream2;
                                obj = c10;
                            } catch (Throwable th5) {
                                fileInputStream = fileInputStream2;
                                th2 = th5;
                                r02 = this;
                                throw th2;
                            }
                        } catch (FileNotFoundException e10) {
                            e = e10;
                            r02 = this;
                            if (!r02.d().exists()) {
                                return r02.f17583b.a();
                            }
                            throw e;
                        }
                    }
                    aj.t.F(fileInputStream, null);
                    return obj;
                }
            }
            if (i10 == 0) {
            }
            aj.t.F(fileInputStream, null);
            return obj;
        } catch (FileNotFoundException e11) {
            e = e11;
        }
        r02 = new g(this, aVar);
        Object obj2 = r02.f17620c;
        ds.a aVar22 = ds.a.COROUTINE_SUSPENDED;
        i10 = r02.f17622e;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0083 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0072 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(cs.a<? super T> aVar) {
        h hVar;
        int i10;
        p pVar;
        Object a10;
        CorruptionException corruptionException;
        p pVar2;
        CorruptionException corruptionException2;
        if (aVar instanceof h) {
            hVar = (h) aVar;
            int i11 = hVar.f17627e;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                hVar.f17627e = i11 - Integer.MIN_VALUE;
                Object obj = hVar.f17625c;
                Object obj2 = ds.a.COROUTINE_SUSPENDED;
                i10 = hVar.f17627e;
                if (i10 == 0) {
                    if (i10 != 1) {
                        if (i10 != 2) {
                            if (i10 == 3) {
                                Object obj3 = hVar.f17624b;
                                corruptionException2 = (CorruptionException) hVar.f17623a;
                                try {
                                    yr.i.b(obj);
                                    return obj3;
                                } catch (IOException e10) {
                                    e = e10;
                                    yr.a.a(corruptionException2, e);
                                    throw corruptionException2;
                                }
                            }
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        corruptionException = (CorruptionException) hVar.f17624b;
                        p pVar3 = (p) hVar.f17623a;
                        yr.i.b(obj);
                        pVar2 = pVar3;
                        try {
                            hVar.f17623a = corruptionException;
                            hVar.f17624b = obj;
                            hVar.f17627e = 3;
                            if (pVar2.k(obj, hVar) != obj2) {
                                return obj2;
                            }
                            return obj;
                        } catch (IOException e11) {
                            e = e11;
                            corruptionException2 = corruptionException;
                            yr.a.a(corruptionException2, e);
                            throw corruptionException2;
                        }
                    }
                    pVar = (p) hVar.f17623a;
                    try {
                        yr.i.b(obj);
                    } catch (CorruptionException e12) {
                        e = e12;
                        j1.a<T> aVar2 = pVar.f17584c;
                        hVar.f17623a = pVar;
                        hVar.f17624b = e;
                        hVar.f17627e = 2;
                        a10 = aVar2.a(e);
                        if (a10 != obj2) {
                            return obj2;
                        }
                        p pVar4 = pVar;
                        corruptionException = e;
                        obj = a10;
                        pVar2 = pVar4;
                        hVar.f17623a = corruptionException;
                        hVar.f17624b = obj;
                        hVar.f17627e = 3;
                        if (pVar2.k(obj, hVar) != obj2) {
                        }
                    }
                } else {
                    yr.i.b(obj);
                    try {
                        hVar.f17623a = this;
                        hVar.f17627e = 1;
                        obj = h(hVar);
                        if (obj == obj2) {
                            return obj2;
                        }
                    } catch (CorruptionException e13) {
                        e = e13;
                        pVar = this;
                        j1.a<T> aVar22 = pVar.f17584c;
                        hVar.f17623a = pVar;
                        hVar.f17624b = e;
                        hVar.f17627e = 2;
                        a10 = aVar22.a(e);
                        if (a10 != obj2) {
                        }
                    }
                }
                return obj;
            }
        }
        hVar = new h(this, aVar);
        Object obj4 = hVar.f17625c;
        Object obj22 = ds.a.COROUTINE_SUSPENDED;
        i10 = hVar.f17627e;
        if (i10 == 0) {
        }
        return obj4;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object j(cs.a aVar, CoroutineContext coroutineContext, Function2 function2) {
        y yVar;
        Object obj;
        int i10;
        p pVar;
        j1.b bVar;
        Object obj2;
        p pVar2;
        int i11;
        if (aVar instanceof y) {
            yVar = (y) aVar;
            int i12 = yVar.f17669f;
            if ((i12 & Integer.MIN_VALUE) != 0) {
                yVar.f17669f = i12 - Integer.MIN_VALUE;
                obj = yVar.f17667d;
                Object obj3 = ds.a.COROUTINE_SUSPENDED;
                i10 = yVar.f17669f;
                if (i10 == 0) {
                    if (i10 != 1) {
                        if (i10 == 2) {
                            obj2 = yVar.f17665b;
                            pVar2 = yVar.f17664a;
                            yr.i.b(obj);
                            zs.s sVar = pVar2.h;
                            if (obj2 == null) {
                                i11 = obj2.hashCode();
                            } else {
                                i11 = 0;
                            }
                            sVar.setValue(new j1.b(obj2, i11));
                            return obj2;
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    obj2 = yVar.f17666c;
                    bVar = (j1.b) yVar.f17665b;
                    p pVar3 = yVar.f17664a;
                    yr.i.b(obj);
                    pVar = pVar3;
                } else {
                    yr.i.b(obj);
                    j1.b bVar2 = (j1.b) this.h.b();
                    bVar2.a();
                    Object obj4 = bVar2.f17547a;
                    z zVar = new z(function2, obj4, null);
                    yVar.f17664a = this;
                    yVar.f17665b = bVar2;
                    yVar.f17666c = obj4;
                    yVar.f17669f = 1;
                    Object d5 = ws.h.d(yVar, coroutineContext, zVar);
                    if (d5 == obj3) {
                        return obj3;
                    }
                    pVar = this;
                    bVar = bVar2;
                    obj = d5;
                    obj2 = obj4;
                }
                bVar.a();
                if (!Intrinsics.a(obj2, obj)) {
                    yVar.f17664a = pVar;
                    yVar.f17665b = obj;
                    yVar.f17666c = null;
                    yVar.f17669f = 2;
                    if (pVar.k(obj, yVar) == obj3) {
                        return obj3;
                    }
                    obj2 = obj;
                    pVar2 = pVar;
                    zs.s sVar2 = pVar2.h;
                    if (obj2 == null) {
                    }
                    sVar2.setValue(new j1.b(obj2, i11));
                }
                return obj2;
            }
        }
        yVar = new y(this, aVar);
        obj = yVar.f17667d;
        Object obj32 = ds.a.COROUTINE_SUSPENDED;
        i10 = yVar.f17669f;
        if (i10 == 0) {
        }
        bVar.a();
        if (!Intrinsics.a(obj2, obj)) {
        }
        return obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00a4 A[Catch: IOException -> 0x00bb, TRY_ENTER, TryCatch #2 {IOException -> 0x00bb, blocks: (B:14:0x0094, B:19:0x00a4, B:20:0x00ba, B:28:0x00c2, B:29:0x00c5, B:45:0x006a, B:25:0x00c0), top: B:44:0x006a, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object k(T t7, @NotNull cs.a<? super Unit> aVar) {
        i iVar;
        int i10;
        File file;
        FileOutputStream fileOutputStream;
        p<T> pVar;
        FileOutputStream fileOutputStream2;
        FileOutputStream fileOutputStream3;
        if (aVar instanceof i) {
            iVar = (i) aVar;
            int i11 = iVar.f17634i;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                iVar.f17634i = i11 - Integer.MIN_VALUE;
                Object obj = iVar.f17632e;
                ds.a aVar2 = ds.a.COROUTINE_SUSPENDED;
                i10 = iVar.f17634i;
                if (i10 == 0) {
                    if (i10 == 1) {
                        fileOutputStream2 = iVar.f17631d;
                        fileOutputStream3 = iVar.f17630c;
                        file = iVar.f17629b;
                        pVar = iVar.f17628a;
                        try {
                            yr.i.b(obj);
                        } catch (Throwable th2) {
                            th = th2;
                            fileOutputStream = fileOutputStream3;
                            try {
                                throw th;
                            } catch (Throwable th3) {
                                aj.t.F(fileOutputStream, th);
                                throw th3;
                            }
                        }
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    yr.i.b(obj);
                    File d5 = d();
                    File parentFile = d5.getCanonicalFile().getParentFile();
                    if (parentFile != null) {
                        parentFile.mkdirs();
                        if (!parentFile.isDirectory()) {
                            throw new IOException(Intrinsics.i(d5, "Unable to create parent directories of "));
                        }
                    }
                    file = new File(Intrinsics.i(this.f17587f, d().getAbsolutePath()));
                    try {
                        fileOutputStream = new FileOutputStream(file);
                        try {
                            l<T> lVar = this.f17583b;
                            b bVar = new b(fileOutputStream);
                            iVar.f17628a = this;
                            iVar.f17629b = file;
                            iVar.f17630c = fileOutputStream;
                            iVar.f17631d = fileOutputStream;
                            iVar.f17634i = 1;
                            if (lVar.b(t7, bVar) == aVar2) {
                                return aVar2;
                            }
                            pVar = this;
                            fileOutputStream2 = fileOutputStream;
                            fileOutputStream3 = fileOutputStream2;
                        } catch (Throwable th4) {
                            th = th4;
                            throw th;
                        }
                    } catch (IOException e10) {
                        if (file.exists()) {
                            file.delete();
                        }
                        throw e10;
                    }
                }
                fileOutputStream2.getFD().sync();
                Unit unit = Unit.f21786a;
                aj.t.F(fileOutputStream3, null);
                if (!file.renameTo(pVar.d())) {
                    return Unit.f21786a;
                }
                throw new IOException("Unable to rename " + file + ".This likely means that there are multiple instances of DataStore for this file. Ensure that you are only creating a single instance of datastore for this file.");
            }
        }
        iVar = new i(this, aVar);
        Object obj2 = iVar.f17632e;
        ds.a aVar22 = ds.a.COROUTINE_SUSPENDED;
        i10 = iVar.f17634i;
        if (i10 == 0) {
        }
        fileOutputStream2.getFD().sync();
        Unit unit2 = Unit.f21786a;
        aj.t.F(fileOutputStream3, null);
        if (!file.renameTo(pVar.d())) {
        }
    }
}
