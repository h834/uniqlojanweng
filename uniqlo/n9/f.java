package n9;

import com.uniqlo.sg.catalogue.R;
import java.util.Calendar;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Account.kt */
/* loaded from: classes.dex */
public final class f extends a {

    /* renamed from: q, reason: collision with root package name */
    public final Integer f24324q;

    /* renamed from: r, reason: collision with root package name */
    public final Integer f24325r;

    /* renamed from: s, reason: collision with root package name */
    public final String f24326s;

    /* renamed from: t, reason: collision with root package name */
    public final long f24327t;

    public f() {
        this(null, null, null, null, null, null, null, null, null, 4095);
    }

    public final Integer b() {
        Integer num;
        Integer num2 = this.f24324q;
        if (num2 != null && (num = this.f24325r) != null) {
            long currentTimeMillis = System.currentTimeMillis();
            Calendar calendar = Calendar.getInstance();
            calendar.set(1, num2.intValue() + 2000);
            calendar.set(2, num.intValue() - 1);
            if (calendar.getTimeInMillis() - currentTimeMillis < 0) {
                return Integer.valueOf(R.string.text_uqpay_credit_card_expiration_date_expires);
            }
            return Integer.valueOf(R.string.text_uqpay_credit_card_expiration_date_soon);
        }
        return null;
    }

    public final boolean c(boolean z10) {
        Integer num;
        Integer num2 = this.f24324q;
        if (num2 == null || (num = this.f24325r) == null) {
            return true;
        }
        long currentTimeMillis = System.currentTimeMillis();
        Calendar calendar = Calendar.getInstance();
        calendar.set(5, 1);
        calendar.set(1, num2.intValue() + 2000);
        calendar.set(2, num.intValue() - 1);
        if (z10) {
            if (calendar.getTimeInMillis() < currentTimeMillis) {
                return true;
            }
            return false;
        }
        if (calendar.getTimeInMillis() - currentTimeMillis < this.f24327t) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public f(Integer num, Integer num2, String str, String str2, String str3, String str4, v9.a aVar, String str5, Boolean bool, int i10) {
        super(type, r8, false, r10, r6, cardBrand, r5, r1);
        Integer num3 = (i10 & 1) != 0 ? r3 : num;
        r3 = (i10 & 2) == 0 ? num2 : 0;
        String str6 = (i10 & 8) != 0 ? "" : str;
        String str7 = (i10 & 16) != 0 ? null : str2;
        c type = (i10 & 32) != 0 ? c.CREDIT_CARD : null;
        String str8 = (i10 & 64) != 0 ? "" : str3;
        String str9 = (i10 & 256) != 0 ? "" : str4;
        v9.a cardBrand = (i10 & 512) != 0 ? v9.a.UNKNOWN : aVar;
        String str10 = (i10 & 1024) == 0 ? str5 : "";
        Boolean bool2 = (i10 & 2048) != 0 ? Boolean.FALSE : bool;
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(cardBrand, "cardBrand");
        this.f24324q = num3;
        this.f24325r = r3;
        this.f24326s = str6;
        this.f24327t = 7776000000L;
    }
}
