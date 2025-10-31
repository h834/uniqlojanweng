package l7;

import com.fastretailing.data.uqpay.entity.PayInformation;
import kotlin.jvm.functions.Function0;

/* compiled from: AccountDataManagerV1Impl.kt */
/* loaded from: classes.dex */
public final class o extends ms.j implements Function0<wq.b> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p<Object, Object> f22291a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f22292b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f22293c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f22294d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f22295e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ PayInformation f22296f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(p<Object, Object> pVar, String str, String str2, boolean z10, boolean z11, PayInformation payInformation) {
        super(0);
        this.f22291a = pVar;
        this.f22292b = str;
        this.f22293c = str2;
        this.f22294d = z10;
        this.f22295e = z11;
        this.f22296f = payInformation;
    }

    @Override // kotlin.jvm.functions.Function0
    public final wq.b invoke() {
        return this.f22291a.c(this.f22292b, this.f22293c, false, this.f22294d, this.f22295e, this.f22296f);
    }
}
