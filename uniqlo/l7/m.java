package l7;

import com.fastretailing.data.uqpay.entity.PayInformation;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AccountDataManagerV1Impl.kt */
/* loaded from: classes.dex */
public final class m<T, R> implements yq.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PayInformation f22287a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p<Object, Object> f22288b;

    public m(PayInformation payInformation, p<Object, Object> pVar) {
        this.f22287a = payInformation;
        this.f22288b = pVar;
    }

    @Override // yq.j
    public final Object apply(Object obj) {
        st.d it = (st.d) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        PayInformation payInformation = this.f22287a;
        if (payInformation != null) {
            f0 f0Var = this.f22288b.f22297a;
            f0Var.getClass();
            Intrinsics.checkNotNullParameter(payInformation, "payInformation");
            w7.b bVar = f0Var.f22263c;
            return f0Var.f22262b.a(bVar.B0(), bVar.getLocale(), payInformation).d(new ir.k(new k(it, 0)));
        }
        return new ir.k(new l(it, 0));
    }
}
