package ws;

import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ws.c;

/* compiled from: Await.kt */
/* loaded from: classes2.dex */
public final class d {

    /* compiled from: Await.kt */
    @es.e(c = "kotlinx.coroutines.AwaitKt", f = "Await.kt", l = {54}, m = "joinAll")
    /* loaded from: classes2.dex */
    public static final class a extends es.c {

        /* renamed from: a, reason: collision with root package name */
        public Object[] f34910a;

        /* renamed from: b, reason: collision with root package name */
        public int f34911b;

        /* renamed from: c, reason: collision with root package name */
        public int f34912c;

        /* renamed from: d, reason: collision with root package name */
        public /* synthetic */ Object f34913d;

        /* renamed from: e, reason: collision with root package name */
        public int f34914e;

        public a(cs.a<? super a> aVar) {
            super(aVar);
        }

        @Override // es.a
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f34913d = obj;
            this.f34914e |= Integer.MIN_VALUE;
            return d.c(null, this);
        }
    }

    public static final <T> Object a(@NotNull n0<? extends T>[] n0VarArr, @NotNull cs.a<? super List<? extends T>> frame) {
        boolean z10;
        if (n0VarArr.length == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            return zr.b0.f39229a;
        }
        c cVar = new c(n0VarArr);
        m mVar = new m(1, ds.b.c(frame));
        mVar.t();
        int length = n0VarArr.length;
        c.a[] aVarArr = new c.a[length];
        for (int i10 = 0; i10 < length; i10++) {
            n0<? extends T> n0Var = n0VarArr[i10];
            n0Var.start();
            c.a aVar = new c.a(mVar);
            aVar.f34902f = n0Var.invokeOnCompletion(aVar);
            Unit unit = Unit.f21786a;
            aVarArr[i10] = aVar;
        }
        c.b bVar = new c.b(aVarArr);
        for (int i11 = 0; i11 < length; i11++) {
            c.a aVar2 = aVarArr[i11];
            aVar2.getClass();
            c.a.f34900p.set(aVar2, bVar);
        }
        if (!(m.f34951i.get(mVar) instanceof c2)) {
            bVar.h();
        } else {
            mVar.v(bVar);
        }
        Object s10 = mVar.s();
        if (s10 == ds.a.COROUTINE_SUSPENDED) {
            Intrinsics.checkNotNullParameter(frame, "frame");
        }
        return s10;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object b(@NotNull List list, @NotNull cs.a aVar) {
        e eVar;
        int i10;
        Iterator it;
        if (aVar instanceof e) {
            eVar = (e) aVar;
            int i11 = eVar.f34928c;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                eVar.f34928c = i11 - Integer.MIN_VALUE;
                Object obj = eVar.f34927b;
                ds.a aVar2 = ds.a.COROUTINE_SUSPENDED;
                i10 = eVar.f34928c;
                if (i10 == 0) {
                    if (i10 == 1) {
                        it = eVar.f34926a;
                        yr.i.b(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    yr.i.b(obj);
                    it = list.iterator();
                }
                while (it.hasNext()) {
                    o1 o1Var = (o1) it.next();
                    eVar.f34926a = it;
                    eVar.f34928c = 1;
                    if (o1Var.join(eVar) == aVar2) {
                        return aVar2;
                    }
                }
                return Unit.f21786a;
            }
        }
        eVar = new e(aVar);
        Object obj2 = eVar.f34927b;
        ds.a aVar22 = ds.a.COROUTINE_SUSPENDED;
        i10 = eVar.f34928c;
        if (i10 == 0) {
        }
        while (it.hasNext()) {
        }
        return Unit.f21786a;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x0050 -> B:10:0x0053). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object c(@NotNull o1[] o1VarArr, @NotNull cs.a<? super Unit> aVar) {
        a aVar2;
        int i10;
        int i11;
        o1[] o1VarArr2;
        int length;
        if (aVar instanceof a) {
            aVar2 = (a) aVar;
            int i12 = aVar2.f34914e;
            if ((i12 & Integer.MIN_VALUE) != 0) {
                aVar2.f34914e = i12 - Integer.MIN_VALUE;
                Object obj = aVar2.f34913d;
                ds.a aVar3 = ds.a.COROUTINE_SUSPENDED;
                i10 = aVar2.f34914e;
                if (i10 == 0) {
                    if (i10 == 1) {
                        length = aVar2.f34912c;
                        i11 = aVar2.f34911b;
                        o1[] o1VarArr3 = (o1[]) aVar2.f34910a;
                        yr.i.b(obj);
                        o1VarArr2 = o1VarArr3;
                        i11++;
                        if (i11 < length) {
                            o1 o1Var = o1VarArr2[i11];
                            aVar2.f34910a = o1VarArr2;
                            aVar2.f34911b = i11;
                            aVar2.f34912c = length;
                            aVar2.f34914e = 1;
                            if (o1Var.join(aVar2) == aVar3) {
                                return aVar3;
                            }
                            i11++;
                            if (i11 < length) {
                                return Unit.f21786a;
                            }
                        }
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    yr.i.b(obj);
                    i11 = 0;
                    o1VarArr2 = o1VarArr;
                    length = o1VarArr.length;
                    if (i11 < length) {
                    }
                }
            }
        }
        aVar2 = new a(aVar);
        Object obj2 = aVar2.f34913d;
        ds.a aVar32 = ds.a.COROUTINE_SUSPENDED;
        i10 = aVar2.f34914e;
        if (i10 == 0) {
        }
    }
}
