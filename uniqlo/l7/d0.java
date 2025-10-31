package l7;

import com.fastretailing.data.uqpay.entity.PayInformation;
import kotlin.jvm.functions.Function0;

/* compiled from: AccountDataManagerV2Impl.kt */
/* loaded from: classes.dex */
public final class d0 extends ms.j implements Function0<wq.b> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e0<Object, Object> f22243a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f22244b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f22245c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f22246d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f22247e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ PayInformation f22248f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(e0<Object, Object> e0Var, String str, String str2, boolean z10, boolean z11, PayInformation payInformation) {
        super(0);
        this.f22243a = e0Var;
        this.f22244b = str;
        this.f22245c = str2;
        this.f22246d = z10;
        this.f22247e = z11;
        this.f22248f = payInformation;
    }

    @Override // kotlin.jvm.functions.Function0
    public final wq.b invoke() {
        return this.f22243a.c(this.f22244b, this.f22245c, false, this.f22246d, this.f22247e, this.f22248f);
    }
}
