package i;

import android.content.Context;
import android.location.LocationManager;
import androidx.annotation.NonNull;

/* compiled from: TwilightManager.java */
/* loaded from: classes.dex */
public final class u {

    /* renamed from: d, reason: collision with root package name */
    public static u f16706d;

    /* renamed from: a, reason: collision with root package name */
    public final Context f16707a;

    /* renamed from: b, reason: collision with root package name */
    public final LocationManager f16708b;

    /* renamed from: c, reason: collision with root package name */
    public final a f16709c = new a();

    /* compiled from: TwilightManager.java */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public boolean f16710a;

        /* renamed from: b, reason: collision with root package name */
        public long f16711b;
    }

    public u(@NonNull Context context, @NonNull LocationManager locationManager) {
        this.f16707a = context;
        this.f16708b = locationManager;
    }
}
