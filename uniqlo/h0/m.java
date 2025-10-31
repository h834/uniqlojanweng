package h0;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.graphics.Bitmap;
import android.media.AudioAttributes;
import android.net.Uri;
import android.os.Bundle;
import android.widget.RemoteViews;
import androidx.annotation.NonNull;
import java.util.ArrayList;

/* compiled from: NotificationCompat.java */
/* loaded from: classes.dex */
public final class m {

    /* renamed from: a, reason: collision with root package name */
    public final Context f15014a;

    /* renamed from: e, reason: collision with root package name */
    public CharSequence f15018e;

    /* renamed from: f, reason: collision with root package name */
    public CharSequence f15019f;

    /* renamed from: g, reason: collision with root package name */
    public PendingIntent f15020g;
    public Bitmap h;

    /* renamed from: i, reason: collision with root package name */
    public int f15021i;

    /* renamed from: j, reason: collision with root package name */
    public int f15022j;

    /* renamed from: l, reason: collision with root package name */
    public o f15024l;

    /* renamed from: n, reason: collision with root package name */
    public Bundle f15026n;

    /* renamed from: q, reason: collision with root package name */
    public RemoteViews f15029q;

    /* renamed from: r, reason: collision with root package name */
    public RemoteViews f15030r;

    /* renamed from: s, reason: collision with root package name */
    public String f15031s;

    /* renamed from: t, reason: collision with root package name */
    public final boolean f15032t;
    public final Notification u;

    /* renamed from: v, reason: collision with root package name */
    @Deprecated
    public final ArrayList<String> f15033v;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList<i> f15015b = new ArrayList<>();

    /* renamed from: c, reason: collision with root package name */
    @NonNull
    public final ArrayList<u> f15016c = new ArrayList<>();

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList<i> f15017d = new ArrayList<>();

    /* renamed from: k, reason: collision with root package name */
    public boolean f15023k = true;

    /* renamed from: m, reason: collision with root package name */
    public boolean f15025m = false;

    /* renamed from: o, reason: collision with root package name */
    public int f15027o = 0;

    /* renamed from: p, reason: collision with root package name */
    public int f15028p = 0;

    public m(@NonNull Context context, @NonNull String str) {
        Notification notification = new Notification();
        this.u = notification;
        this.f15014a = context;
        this.f15031s = str;
        notification.when = System.currentTimeMillis();
        notification.audioStreamType = -1;
        this.f15022j = 0;
        this.f15033v = new ArrayList<>();
        this.f15032t = true;
    }

    public static CharSequence b(String str) {
        if (str == null) {
            return str;
        }
        if (str.length() > 5120) {
            return str.subSequence(0, 5120);
        }
        return str;
    }

    @NonNull
    public final Notification a() {
        Bundle bundle;
        p pVar = new p(this);
        m mVar = pVar.f15037c;
        o oVar = mVar.f15024l;
        if (oVar != null) {
            oVar.b(pVar);
        }
        if (oVar != null) {
            oVar.e();
        }
        Notification build = pVar.f15036b.build();
        RemoteViews remoteViews = mVar.f15029q;
        if (remoteViews != null) {
            build.contentView = remoteViews;
        }
        if (oVar != null) {
            oVar.d();
        }
        if (oVar != null) {
            mVar.f15024l.f();
        }
        if (oVar != null && (bundle = build.extras) != null) {
            oVar.a(bundle);
        }
        return build;
    }

    @NonNull
    public final void c(boolean z10) {
        Notification notification = this.u;
        if (z10) {
            notification.flags |= 16;
        } else {
            notification.flags &= -17;
        }
    }

    @NonNull
    public final void d(Uri uri) {
        Notification notification = this.u;
        notification.sound = uri;
        notification.audioStreamType = -1;
        notification.audioAttributes = new AudioAttributes.Builder().setContentType(4).setUsage(5).build();
    }

    @NonNull
    public final void e(o oVar) {
        if (this.f15024l != oVar) {
            this.f15024l = oVar;
            if (oVar != null) {
                oVar.g(this);
            }
        }
    }
}
