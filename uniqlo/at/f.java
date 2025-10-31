package at;

import bt.y;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Unit;
import kotlin.collections.IndexedValue;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import ls.n;
import org.jetbrains.annotations.NotNull;
import ws.c1;
import ws.d0;
import ws.g0;
import ws.k2;
import ws.r1;
import ws.r2;
import ws.t0;
import ys.j;

/* compiled from: Combine.kt */
@es.e(c = "kotlinx.coroutines.flow.internal.CombineKt$combineInternal$2", f = "Combine.kt", l = {54, 76, 79}, m = "invokeSuspend")
/* loaded from: classes2.dex */
public final class f extends es.j implements Function2<g0, cs.a<? super Unit>, Object> {

    /* renamed from: a, reason: collision with root package name */
    public ys.f f6290a;

    /* renamed from: b, reason: collision with root package name */
    public byte[] f6291b;

    /* renamed from: c, reason: collision with root package name */
    public int f6292c;

    /* renamed from: d, reason: collision with root package name */
    public int f6293d;

    /* renamed from: e, reason: collision with root package name */
    public int f6294e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f6295f;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ zs.e<Object>[] f6296i;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ Function0<Object[]> f6297p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ n<zs.f<Object>, Object[], cs.a<? super Unit>, Object> f6298q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ zs.f<Object> f6299r;

    /* compiled from: Combine.kt */
    @es.e(c = "kotlinx.coroutines.flow.internal.CombineKt$combineInternal$2$1", f = "Combine.kt", l = {31}, m = "invokeSuspend")
    /* loaded from: classes2.dex */
    public static final class a extends es.j implements Function2<g0, cs.a<? super Unit>, Object> {

        /* renamed from: a, reason: collision with root package name */
        public int f6300a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ zs.e<Object>[] f6301b;

        /* renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f6302c;

        /* renamed from: d, reason: collision with root package name */
        public final /* synthetic */ AtomicInteger f6303d;

        /* renamed from: e, reason: collision with root package name */
        public final /* synthetic */ ys.f<IndexedValue<Object>> f6304e;

        /* compiled from: Combine.kt */
        /* renamed from: at.f$a$a, reason: collision with other inner class name */
        /* loaded from: classes2.dex */
        public static final class C0065a<T> implements zs.f {

            /* renamed from: a, reason: collision with root package name */
            public final /* synthetic */ ys.f<IndexedValue<Object>> f6305a;

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ int f6306b;

            /* compiled from: Combine.kt */
            @es.e(c = "kotlinx.coroutines.flow.internal.CombineKt$combineInternal$2$1$1", f = "Combine.kt", l = {32, 33}, m = "emit")
            /* renamed from: at.f$a$a$a, reason: collision with other inner class name */
            /* loaded from: classes2.dex */
            public static final class C0066a extends es.c {

                /* renamed from: a, reason: collision with root package name */
                public /* synthetic */ Object f6307a;

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ C0065a<T> f6308b;

                /* renamed from: c, reason: collision with root package name */
                public int f6309c;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public C0066a(C0065a<? super T> c0065a, cs.a<? super C0066a> aVar) {
                    super(aVar);
                    this.f6308b = c0065a;
                }

                @Override // es.a
                public final Object invokeSuspend(@NotNull Object obj) {
                    this.f6307a = obj;
                    this.f6309c |= Integer.MIN_VALUE;
                    return this.f6308b.d(null, this);
                }
            }

            public C0065a(ys.f<IndexedValue<Object>> fVar, int i10) {
                this.f6305a = fVar;
                this.f6306b = i10;
            }

            /* JADX WARN: Removed duplicated region for block: B:19:0x005e  */
            /* JADX WARN: Removed duplicated region for block: B:21:0x0064  */
            /* JADX WARN: Removed duplicated region for block: B:24:0x00d6  */
            /* JADX WARN: Removed duplicated region for block: B:26:0x00de  */
            /* JADX WARN: Removed duplicated region for block: B:28:0x00e2 A[RETURN] */
            /* JADX WARN: Removed duplicated region for block: B:29:0x0068  */
            /* JADX WARN: Removed duplicated region for block: B:43:0x00c6  */
            /* JADX WARN: Removed duplicated region for block: B:44:0x00c9  */
            /* JADX WARN: Removed duplicated region for block: B:63:0x0061  */
            /* JADX WARN: Removed duplicated region for block: B:64:0x0037  */
            /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
            @Override // zs.f
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object d(T t7, @NotNull cs.a<? super Unit> aVar) {
                C0066a frame;
                Object obj;
                int i10;
                cs.a c10;
                bt.i iVar;
                boolean z10;
                Object obj2;
                Object obj3;
                if (aVar instanceof C0066a) {
                    frame = (C0066a) aVar;
                    int i11 = frame.f6309c;
                    if ((i11 & Integer.MIN_VALUE) != 0) {
                        frame.f6309c = i11 - Integer.MIN_VALUE;
                        Object obj4 = frame.f6307a;
                        obj = ds.a.COROUTINE_SUSPENDED;
                        i10 = frame.f6309c;
                        boolean z11 = true;
                        if (i10 == 0) {
                            if (i10 != 1) {
                                if (i10 == 2) {
                                    yr.i.b(obj4);
                                    return Unit.f21786a;
                                }
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            yr.i.b(obj4);
                        } else {
                            yr.i.b(obj4);
                            IndexedValue indexedValue = new IndexedValue(this.f6306b, t7);
                            frame.f6309c = 1;
                            if (this.f6305a.g(indexedValue, frame) == obj) {
                                return obj;
                            }
                        }
                        frame.f6309c = 2;
                        CoroutineContext context = frame.getContext();
                        r1.c(context);
                        c10 = ds.b.c(frame);
                        if (!(c10 instanceof bt.i)) {
                            iVar = (bt.i) c10;
                        } else {
                            iVar = null;
                        }
                        if (iVar != null) {
                            obj2 = Unit.f21786a;
                        } else {
                            d0 d0Var = iVar.f6973d;
                            if (d0Var.I0()) {
                                iVar.f6975f = Unit.f21786a;
                                iVar.f34973c = 1;
                                d0Var.H0(context, iVar);
                            } else {
                                r2 r2Var = new r2();
                                CoroutineContext plus = context.plus(r2Var);
                                Unit unit = Unit.f21786a;
                                iVar.f6975f = unit;
                                iVar.f34973c = 1;
                                d0Var.H0(plus, iVar);
                                if (r2Var.f34970b) {
                                    c1 a10 = k2.a();
                                    zr.h<t0<?>> hVar = a10.f34909e;
                                    if (hVar != null) {
                                        z10 = hVar.isEmpty();
                                    } else {
                                        z10 = true;
                                    }
                                    if (!z10) {
                                        if (a10.M0()) {
                                            iVar.f6975f = unit;
                                            iVar.f34973c = 1;
                                            a10.K0(iVar);
                                            if (!z11) {
                                                obj2 = ds.a.COROUTINE_SUSPENDED;
                                            } else {
                                                obj2 = Unit.f21786a;
                                            }
                                        } else {
                                            a10.L0(true);
                                            try {
                                                iVar.run();
                                                do {
                                                } while (a10.O0());
                                            } finally {
                                                try {
                                                } finally {
                                                }
                                            }
                                        }
                                    }
                                    z11 = false;
                                    if (!z11) {
                                    }
                                }
                            }
                            obj2 = obj;
                        }
                        obj3 = ds.a.COROUTINE_SUSPENDED;
                        if (obj2 == obj3) {
                            Intrinsics.checkNotNullParameter(frame, "frame");
                        }
                        if (obj2 != obj3) {
                            obj2 = Unit.f21786a;
                        }
                        if (obj2 == obj) {
                            return obj;
                        }
                        return Unit.f21786a;
                    }
                }
                frame = new C0066a(this, aVar);
                Object obj42 = frame.f6307a;
                obj = ds.a.COROUTINE_SUSPENDED;
                i10 = frame.f6309c;
                boolean z112 = true;
                if (i10 == 0) {
                }
                frame.f6309c = 2;
                CoroutineContext context2 = frame.getContext();
                r1.c(context2);
                c10 = ds.b.c(frame);
                if (!(c10 instanceof bt.i)) {
                }
                if (iVar != null) {
                }
                obj3 = ds.a.COROUTINE_SUSPENDED;
                if (obj2 == obj3) {
                }
                if (obj2 != obj3) {
                }
                if (obj2 == obj) {
                }
                return Unit.f21786a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(zs.e<Object>[] eVarArr, int i10, AtomicInteger atomicInteger, ys.f<IndexedValue<Object>> fVar, cs.a<? super a> aVar) {
            super(2, aVar);
            this.f6301b = eVarArr;
            this.f6302c = i10;
            this.f6303d = atomicInteger;
            this.f6304e = fVar;
        }

        @Override // es.a
        @NotNull
        public final cs.a<Unit> create(Object obj, @NotNull cs.a<?> aVar) {
            return new a(this.f6301b, this.f6302c, this.f6303d, this.f6304e, aVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(g0 g0Var, cs.a<? super Unit> aVar) {
            return ((a) create(g0Var, aVar)).invokeSuspend(Unit.f21786a);
        }

        @Override // es.a
        public final Object invokeSuspend(@NotNull Object obj) {
            ds.a aVar = ds.a.COROUTINE_SUSPENDED;
            int i10 = this.f6300a;
            AtomicInteger atomicInteger = this.f6303d;
            ys.f<IndexedValue<Object>> fVar = this.f6304e;
            try {
                if (i10 != 0) {
                    if (i10 == 1) {
                        yr.i.b(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    yr.i.b(obj);
                    zs.e<Object>[] eVarArr = this.f6301b;
                    int i11 = this.f6302c;
                    zs.e<Object> eVar = eVarArr[i11];
                    C0065a c0065a = new C0065a(fVar, i11);
                    this.f6300a = 1;
                    if (eVar.a(c0065a, this) == aVar) {
                        return aVar;
                    }
                }
                if (atomicInteger.decrementAndGet() == 0) {
                    fVar.h(null);
                }
                return Unit.f21786a;
            } finally {
                if (atomicInteger.decrementAndGet() == 0) {
                    fVar.h(null);
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(cs.a aVar, Function0 function0, n nVar, zs.f fVar, zs.e[] eVarArr) {
        super(2, aVar);
        this.f6296i = eVarArr;
        this.f6297p = function0;
        this.f6298q = nVar;
        this.f6299r = fVar;
    }

    @Override // es.a
    @NotNull
    public final cs.a<Unit> create(Object obj, @NotNull cs.a<?> aVar) {
        f fVar = new f(aVar, this.f6297p, this.f6298q, this.f6299r, this.f6296i);
        fVar.f6295f = obj;
        return fVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(g0 g0Var, cs.a<? super Unit> aVar) {
        return ((f) create(g0Var, aVar)).invokeSuspend(Unit.f21786a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x00da, code lost:
    
        if (r9 != 0) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00dc, code lost:
    
        r13 = r4.f6297p.invoke();
        r14 = r4.f6299r;
        r15 = r4.f6298q;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00e8, code lost:
    
        if (r13 != null) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00ea, code lost:
    
        r4.f6295f = r12;
        r4.f6290a = r11;
        r4.f6291b = r10;
        r4.f6292c = r9;
        r4.f6293d = r2;
        r4.f6294e = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00fa, code lost:
    
        if (r15.a(r14, r12, r4) != r1) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00fc, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00fd, code lost:
    
        zr.k.d(r12, 0, r13, 0, r12.length);
        r4.f6295f = r12;
        r4.f6290a = r11;
        r4.f6291b = r10;
        r4.f6292c = r9;
        r4.f6293d = r2;
        r4.f6294e = 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0112, code lost:
    
        if (r15.a(r14, r13, r4) != r1) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0114, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0024, code lost:
    
        if (r9 != 0) goto L8;
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00c9  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x00fa -> B:7:0x0024). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x0112 -> B:8:0x0115). Please report as a decompilation issue!!! */
    @Override // es.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(@NotNull Object obj) {
        int length;
        Object[] objArr;
        ys.f a10;
        byte[] bArr;
        f fVar;
        int i10;
        Object obj2;
        IndexedValue indexedValue;
        int i11;
        Object obj3;
        ds.a aVar = ds.a.COROUTINE_SUSPENDED;
        int i12 = this.f6294e;
        y yVar = j.f6315b;
        Object obj4 = null;
        int i13 = 2;
        if (i12 != 0) {
            if (i12 != 1) {
                if (i12 != 2) {
                    if (i12 == 3) {
                        i10 = this.f6293d;
                        length = this.f6292c;
                        bArr = this.f6291b;
                        a10 = this.f6290a;
                        objArr = (Object[]) this.f6295f;
                        yr.i.b(obj);
                        fVar = this;
                        obj4 = null;
                        i13 = 2;
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    i10 = this.f6293d;
                    length = this.f6292c;
                    bArr = this.f6291b;
                    a10 = this.f6290a;
                    objArr = (Object[]) this.f6295f;
                    yr.i.b(obj);
                    fVar = this;
                }
            } else {
                i10 = this.f6293d;
                length = this.f6292c;
                bArr = this.f6291b;
                a10 = this.f6290a;
                objArr = (Object[]) this.f6295f;
                yr.i.b(obj);
                obj2 = ((ys.j) obj).f37802a;
                fVar = this;
                if (obj2 instanceof j.b) {
                    obj2 = obj4;
                }
                indexedValue = (IndexedValue) obj2;
                if (indexedValue == null) {
                    return Unit.f21786a;
                }
                while (true) {
                    i11 = indexedValue.f21787a;
                    obj3 = objArr[i11];
                    objArr[i11] = indexedValue.f21788b;
                    if (obj3 == yVar) {
                        length--;
                    }
                    if (bArr[i11] != i10) {
                        bArr[i11] = (byte) i10;
                        Object c10 = a10.c();
                        if (c10 instanceof j.b) {
                            c10 = obj4;
                        }
                        indexedValue = (IndexedValue) c10;
                        if (indexedValue == null) {
                            break;
                        }
                    }
                }
            }
        } else {
            yr.i.b(obj);
            g0 g0Var = (g0) this.f6295f;
            length = this.f6296i.length;
            if (length == 0) {
                return Unit.f21786a;
            }
            objArr = new Object[length];
            zr.k.f(objArr, yVar);
            a10 = ys.i.a(length, null, 6);
            AtomicInteger atomicInteger = new AtomicInteger(length);
            for (int i14 = 0; i14 < length; i14++) {
                ws.h.c(g0Var, null, new a(this.f6296i, i14, atomicInteger, a10, null), 3);
            }
            bArr = new byte[length];
            fVar = this;
            i10 = 0;
        }
        i10 = (byte) (i10 + 1);
        fVar.f6295f = objArr;
        fVar.f6290a = a10;
        fVar.f6291b = bArr;
        fVar.f6292c = length;
        fVar.f6293d = i10;
        fVar.f6294e = 1;
        obj2 = a10.e(fVar);
        if (obj2 == aVar) {
            return aVar;
        }
        if (obj2 instanceof j.b) {
        }
        indexedValue = (IndexedValue) obj2;
        if (indexedValue == null) {
        }
        while (true) {
            i11 = indexedValue.f21787a;
            obj3 = objArr[i11];
            objArr[i11] = indexedValue.f21788b;
            if (obj3 == yVar) {
            }
            if (bArr[i11] != i10) {
            }
        }
    }
}
