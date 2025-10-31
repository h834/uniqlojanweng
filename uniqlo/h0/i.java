package h0;

import android.app.PendingIntent;
import android.os.Bundle;
import androidx.core.graphics.drawable.IconCompat;
import com.uniqlo.sg.catalogue.R;

/* compiled from: NotificationCompat.java */
/* loaded from: classes.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public final Bundle f15000a;

    /* renamed from: b, reason: collision with root package name */
    public IconCompat f15001b;

    /* renamed from: c, reason: collision with root package name */
    public final w[] f15002c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f15003d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f15004e;

    /* renamed from: f, reason: collision with root package name */
    public final int f15005f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f15006g;

    @Deprecated
    public final int h;

    /* renamed from: i, reason: collision with root package name */
    public final CharSequence f15007i;

    /* renamed from: j, reason: collision with root package name */
    public final PendingIntent f15008j;

    /* renamed from: k, reason: collision with root package name */
    public final boolean f15009k;

    public i(String str, PendingIntent pendingIntent) {
        IconCompat a10 = IconCompat.a(null, "", R.drawable.common_full_open_on_phone);
        Bundle bundle = new Bundle();
        this.f15004e = true;
        this.f15001b = a10;
        int i10 = a10.f3031a;
        if ((i10 == -1 ? IconCompat.c.c(a10.f3032b) : i10) == 2) {
            this.h = a10.b();
        }
        this.f15007i = m.b(str);
        this.f15008j = pendingIntent;
        this.f15000a = bundle;
        this.f15002c = null;
        this.f15003d = true;
        this.f15005f = 0;
        this.f15004e = true;
        this.f15006g = false;
        this.f15009k = false;
    }

    public final IconCompat a() {
        int i10;
        if (this.f15001b == null && (i10 = this.h) != 0) {
            this.f15001b = IconCompat.a(null, "", i10);
        }
        return this.f15001b;
    }
}
