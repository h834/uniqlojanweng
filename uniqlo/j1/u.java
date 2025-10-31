package j1;

import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import org.jetbrains.annotations.NotNull;

/* compiled from: Collect.kt */
/* loaded from: classes.dex */
public final class u implements zs.f<a0<Object>> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ zs.f f17645a;

    @es.e(c = "androidx.datastore.core.SingleProcessDataStore$data$1$invokeSuspend$$inlined$map$1$2", f = "SingleProcessDataStore.kt", l = {137}, m = "emit")
    /* loaded from: classes.dex */
    public static final class a extends es.c {

        /* renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f17646a;

        /* renamed from: b, reason: collision with root package name */
        public int f17647b;

        public a(cs.a aVar) {
            super(aVar);
        }

        @Override // es.a
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f17646a = obj;
            this.f17647b |= Integer.MIN_VALUE;
            return u.this.d(null, this);
        }
    }

    public u(zs.f fVar) {
        this.f17645a = fVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    @Override // zs.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(a0<Object> a0Var, @NotNull cs.a aVar) {
        a aVar2;
        int i10;
        if (aVar instanceof a) {
            aVar2 = (a) aVar;
            int i11 = aVar2.f17647b;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                aVar2.f17647b = i11 - Integer.MIN_VALUE;
                Object obj = aVar2.f17646a;
                ds.a aVar3 = ds.a.COROUTINE_SUSPENDED;
                i10 = aVar2.f17647b;
                if (i10 == 0) {
                    if (i10 == 1) {
                        yr.i.b(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    yr.i.b(obj);
                    a0<Object> a0Var2 = a0Var;
                    if (!(a0Var2 instanceof k)) {
                        if (!(a0Var2 instanceof i)) {
                            if (a0Var2 instanceof b) {
                                T t7 = ((b) a0Var2).f17547a;
                                aVar2.f17647b = 1;
                                if (this.f17645a.d(t7, aVar2) == aVar3) {
                                    return aVar3;
                                }
                            } else {
                                if (a0Var2 instanceof b0) {
                                    throw new IllegalStateException("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542".toString());
                                }
                                throw new NoWhenBranchMatchedException();
                            }
                        } else {
                            throw ((i) a0Var2).f17568a;
                        }
                    } else {
                        throw ((k) a0Var2).f17569a;
                    }
                }
                return Unit.f21786a;
            }
        }
        aVar2 = new a(aVar);
        Object obj2 = aVar2.f17646a;
        ds.a aVar32 = ds.a.COROUTINE_SUSPENDED;
        i10 = aVar2.f17647b;
        if (i10 == 0) {
        }
        return Unit.f21786a;
    }
}
