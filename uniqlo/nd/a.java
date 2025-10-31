package nd;

import android.app.PendingIntent;
import java.util.HashMap;
import java.util.Map;

/* compiled from: com.google.android.play:app-update@@2.1.0 */
/* loaded from: classes2.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final int f24358a;

    /* renamed from: b, reason: collision with root package name */
    public final int f24359b;

    /* renamed from: c, reason: collision with root package name */
    public final Integer f24360c;

    /* renamed from: d, reason: collision with root package name */
    public final long f24361d;

    /* renamed from: e, reason: collision with root package name */
    public final long f24362e;

    /* renamed from: f, reason: collision with root package name */
    public final PendingIntent f24363f;

    /* renamed from: g, reason: collision with root package name */
    public final PendingIntent f24364g;
    public final PendingIntent h;

    /* renamed from: i, reason: collision with root package name */
    public final PendingIntent f24365i;

    /* renamed from: j, reason: collision with root package name */
    public final Map f24366j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f24367k = false;

    public a(int i10, int i11, Integer num, long j10, long j11, PendingIntent pendingIntent, PendingIntent pendingIntent2, PendingIntent pendingIntent3, PendingIntent pendingIntent4, HashMap hashMap) {
        this.f24358a = i10;
        this.f24359b = i11;
        this.f24360c = num;
        this.f24361d = j10;
        this.f24362e = j11;
        this.f24363f = pendingIntent;
        this.f24364g = pendingIntent2;
        this.h = pendingIntent3;
        this.f24365i = pendingIntent4;
        this.f24366j = hashMap;
    }

    public final PendingIntent a(o oVar) {
        long j10 = this.f24362e;
        long j11 = this.f24361d;
        boolean z10 = false;
        boolean z11 = oVar.f24403b;
        int i10 = oVar.f24402a;
        if (i10 == 0) {
            PendingIntent pendingIntent = this.f24364g;
            if (pendingIntent != null) {
                return pendingIntent;
            }
            if (z11 && j11 <= j10) {
                z10 = true;
            }
            if (!z10) {
                return null;
            }
            return this.f24365i;
        }
        if (i10 == 1) {
            PendingIntent pendingIntent2 = this.f24363f;
            if (pendingIntent2 != null) {
                return pendingIntent2;
            }
            if (z11 && j11 <= j10) {
                z10 = true;
            }
            if (z10) {
                return this.h;
            }
        }
        return null;
    }
}
