package zs;

import fh.v;
import kotlin.Unit;
import org.jetbrains.annotations.NotNull;

/* compiled from: SafeCollector.common.kt */
/* loaded from: classes2.dex */
public final class j implements e<Object> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f39298a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ls.n f39299b;

    /* compiled from: SafeCollector.common.kt */
    @es.e(c = "kotlinx.coroutines.flow.FlowKt__ErrorsKt$catch$$inlined$unsafeFlow$1", f = "Errors.kt", l = {114, 115}, m = "collect")
    /* loaded from: classes2.dex */
    public static final class a extends es.c {

        /* renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f39300a;

        /* renamed from: b, reason: collision with root package name */
        public int f39301b;

        /* renamed from: d, reason: collision with root package name */
        public j f39303d;

        /* renamed from: e, reason: collision with root package name */
        public f f39304e;

        public a(cs.a aVar) {
            super(aVar);
        }

        @Override // es.a
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f39300a = obj;
            this.f39301b |= Integer.MIN_VALUE;
            return j.this.a(null, this);
        }
    }

    public j(e eVar, v.e eVar2) {
        this.f39298a = eVar;
        this.f39299b = eVar2;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    @Override // zs.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(@NotNull f<? super Object> fVar, @NotNull cs.a<? super Unit> aVar) {
        a aVar2;
        int i10;
        j jVar;
        Throwable th2;
        if (aVar instanceof a) {
            aVar2 = (a) aVar;
            int i11 = aVar2.f39301b;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                aVar2.f39301b = i11 - Integer.MIN_VALUE;
                Object obj = aVar2.f39300a;
                Object obj2 = ds.a.COROUTINE_SUSPENDED;
                i10 = aVar2.f39301b;
                if (i10 == 0) {
                    if (i10 != 1) {
                        if (i10 == 2) {
                            yr.i.b(obj);
                            return Unit.f21786a;
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    fVar = aVar2.f39304e;
                    jVar = aVar2.f39303d;
                    yr.i.b(obj);
                } else {
                    yr.i.b(obj);
                    aVar2.f39303d = this;
                    aVar2.f39304e = fVar;
                    aVar2.f39301b = 1;
                    obj = g.a(aVar2, this.f39298a, fVar);
                    if (obj == obj2) {
                        return obj2;
                    }
                    jVar = this;
                }
                th2 = (Throwable) obj;
                if (th2 != null) {
                    ls.n nVar = jVar.f39299b;
                    aVar2.f39303d = null;
                    aVar2.f39304e = null;
                    aVar2.f39301b = 2;
                    if (nVar.a(fVar, th2, aVar2) == obj2) {
                        return obj2;
                    }
                }
                return Unit.f21786a;
            }
        }
        aVar2 = new a(aVar);
        Object obj3 = aVar2.f39300a;
        Object obj22 = ds.a.COROUTINE_SUSPENDED;
        i10 = aVar2.f39301b;
        if (i10 == 0) {
        }
        th2 = (Throwable) obj3;
        if (th2 != null) {
        }
        return Unit.f21786a;
    }
}
