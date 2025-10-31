package n9;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Account.kt */
/* loaded from: classes.dex */
public final class e extends a {

    /* renamed from: q, reason: collision with root package name */
    public final String f24321q;

    /* renamed from: r, reason: collision with root package name */
    public final String f24322r;

    /* renamed from: s, reason: collision with root package name */
    @NotNull
    public final String f24323s;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public e(String str, String str2, String str3, String registrationDateTime, String paymentMethodId, v9.a cardBrand) {
        super(type, registrationDateTime, false, paymentMethodId, str3, cardBrand, str, Boolean.TRUE);
        c type = c.BANK_ACCOUNT;
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(registrationDateTime, "registrationDateTime");
        Intrinsics.checkNotNullParameter(paymentMethodId, "paymentMethodId");
        Intrinsics.checkNotNullParameter(cardBrand, "cardBrand");
        this.f24321q = str;
        this.f24322r = str2;
        this.f24323s = a0.f.h(str2, str);
    }
}
