package gg;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* compiled from: Utils.java */
/* loaded from: classes2.dex */
public final class i {

    /* renamed from: b, reason: collision with root package name */
    public static final long f14781b = TimeUnit.HOURS.toSeconds(1);

    /* renamed from: c, reason: collision with root package name */
    public static final Pattern f14782c = Pattern.compile("\\AA[\\w-]{38}\\z");

    /* renamed from: d, reason: collision with root package name */
    public static i f14783d;

    /* renamed from: a, reason: collision with root package name */
    public final dt.i f14784a;

    public i(dt.i iVar) {
        this.f14784a = iVar;
    }

    public static i a() {
        if (dt.i.f12368b == null) {
            dt.i.f12368b = new dt.i(29);
        }
        dt.i iVar = dt.i.f12368b;
        if (f14783d == null) {
            f14783d = new i(iVar);
        }
        return f14783d;
    }

    public final boolean b(@NonNull ig.a aVar) {
        if (TextUtils.isEmpty(aVar.f16982d)) {
            return true;
        }
        long j10 = aVar.f16984f + aVar.f16985g;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        this.f14784a.getClass();
        if (j10 < timeUnit.toSeconds(System.currentTimeMillis()) + f14781b) {
            return true;
        }
        return false;
    }
}
