package zs;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;

/* compiled from: Limit.kt */
/* loaded from: classes2.dex */
public final class m<T> implements f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ms.v f39314a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f<T> f39315b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function2<T, cs.a<? super Boolean>, Object> f39316c;

    /* compiled from: Limit.kt */
    @es.e(c = "kotlinx.coroutines.flow.FlowKt__LimitKt$dropWhile$1$1", f = "Limit.kt", l = {37, 38, 40}, m = "emit")
    /* loaded from: classes2.dex */
    public static final class a extends es.c {

        /* renamed from: a, reason: collision with root package name */
        public m f39317a;

        /* renamed from: b, reason: collision with root package name */
        public Object f39318b;

        /* renamed from: c, reason: collision with root package name */
        public /* synthetic */ Object f39319c;

        /* renamed from: d, reason: collision with root package name */
        public final /* synthetic */ m<T> f39320d;

        /* renamed from: e, reason: collision with root package name */
        public int f39321e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(m<? super T> mVar, cs.a<? super a> aVar) {
            super(aVar);
            this.f39320d = mVar;
        }

        @Override // es.a
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f39319c = obj;
            this.f39321e |= Integer.MIN_VALUE;
            return this.f39320d.d(null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public m(ms.v vVar, f<? super T> fVar, Function2<? super T, ? super cs.a<? super Boolean>, ? extends Object> function2) {
        this.f39314a = vVar;
        this.f39315b = fVar;
        this.f39316c = function2;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    @Override // zs.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(T t7, @NotNull cs.a<? super Unit> aVar) {
        a aVar2;
        int i10;
        m<T> mVar;
        if (aVar instanceof a) {
            aVar2 = (a) aVar;
            int i11 = aVar2.f39321e;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                aVar2.f39321e = i11 - Integer.MIN_VALUE;
                Object obj = aVar2.f39319c;
                ds.a aVar3 = ds.a.COROUTINE_SUSPENDED;
                i10 = aVar2.f39321e;
                if (i10 == 0) {
                    if (i10 != 1) {
                        if (i10 != 2) {
                            if (i10 == 3) {
                                yr.i.b(obj);
                            } else {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                        } else {
                            t7 = (T) aVar2.f39318b;
                            mVar = aVar2.f39317a;
                            yr.i.b(obj);
                            if (((Boolean) obj).booleanValue()) {
                                mVar.f39314a.f23713a = true;
                                aVar2.f39317a = null;
                                aVar2.f39318b = null;
                                aVar2.f39321e = 3;
                                if (mVar.f39315b.d(t7, aVar2) == aVar3) {
                                    return aVar3;
                                }
                            } else {
                                return Unit.f21786a;
                            }
                        }
                    } else {
                        yr.i.b(obj);
                        return Unit.f21786a;
                    }
                } else {
                    yr.i.b(obj);
                    if (this.f39314a.f23713a) {
                        aVar2.f39321e = 1;
                        if (this.f39315b.d(t7, aVar2) == aVar3) {
                            return aVar3;
                        }
                        return Unit.f21786a;
                    }
                    aVar2.f39317a = this;
                    aVar2.f39318b = t7;
                    aVar2.f39321e = 2;
                    obj = this.f39316c.invoke(t7, aVar2);
                    if (obj == aVar3) {
                        return aVar3;
                    }
                    mVar = this;
                    if (((Boolean) obj).booleanValue()) {
                    }
                }
                return Unit.f21786a;
            }
        }
        aVar2 = new a(this, aVar);
        Object obj2 = aVar2.f39319c;
        ds.a aVar32 = ds.a.COROUTINE_SUSPENDED;
        i10 = aVar2.f39321e;
        if (i10 == 0) {
        }
        return Unit.f21786a;
    }
}
