package yb;

import java.util.Calendar;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.2 */
/* loaded from: classes.dex */
public final class s extends y2 {

    /* renamed from: d, reason: collision with root package name */
    public long f37261d;

    /* renamed from: e, reason: collision with root package name */
    public String f37262e;

    public s(d2 d2Var) {
        super(d2Var);
    }

    @Override // yb.y2
    public final boolean l() {
        Calendar calendar = Calendar.getInstance();
        this.f37261d = TimeUnit.MINUTES.convert(calendar.get(16) + calendar.get(15), TimeUnit.MILLISECONDS);
        Locale locale = Locale.getDefault();
        String language = locale.getLanguage();
        Locale locale2 = Locale.ENGLISH;
        this.f37262e = ag.x.h(language.toLowerCase(locale2), "-", locale.getCountry().toLowerCase(locale2));
        return false;
    }

    public final long m() {
        j();
        return this.f37261d;
    }

    public final String n() {
        j();
        return this.f37262e;
    }
}
