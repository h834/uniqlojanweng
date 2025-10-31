package com.uniqlo.ja.catalogue.notification;

import a8.c;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.media.RingtoneManager;
import android.net.Uri;
import android.widget.RemoteViews;
import androidx.work.WorkerParameters;
import androidx.work.d;
import androidx.work.rxjava3.RxWorker;
import ar.a;
import com.uniqlo.sg.catalogue.R;
import dr.f;
import dr.r;
import dr.s;
import dr.t;
import h0.n;
import hr.f0;
import hr.l;
import hr.q0;
import ir.m;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import lj.d0;
import lj.o0;
import lj.v;
import nj.e;
import nj.h;
import org.jetbrains.annotations.NotNull;
import wq.p;

/* compiled from: FcmWorker.kt */
@Metadata
/* loaded from: classes2.dex */
public final class FcmWorker extends RxWorker {

    /* renamed from: i, reason: collision with root package name */
    @NotNull
    public final WorkerParameters f10646i;

    /* renamed from: p, reason: collision with root package name */
    @NotNull
    public final h f10647p;

    /* renamed from: q, reason: collision with root package name */
    @NotNull
    public final hj.b f10648q;

    /* renamed from: r, reason: collision with root package name */
    @NotNull
    public final q8.a f10649r;

    /* renamed from: s, reason: collision with root package name */
    @NotNull
    public final xq.a f10650s;

    /* compiled from: FcmWorker.kt */
    /* loaded from: classes2.dex */
    public static final class a implements nj.a {

        /* renamed from: a, reason: collision with root package name */
        @NotNull
        public final wr.a<h> f10651a;

        /* renamed from: b, reason: collision with root package name */
        @NotNull
        public final hj.b f10652b;

        /* renamed from: c, reason: collision with root package name */
        @NotNull
        public final q8.a f10653c;

        public a(@NotNull wr.a<h> notificationUseCase, @NotNull hj.b appsFlyerManager, @NotNull q8.a accountPreferences) {
            Intrinsics.checkNotNullParameter(notificationUseCase, "notificationUseCase");
            Intrinsics.checkNotNullParameter(appsFlyerManager, "appsFlyerManager");
            Intrinsics.checkNotNullParameter(accountPreferences, "accountPreferences");
            this.f10651a = notificationUseCase;
            this.f10652b = appsFlyerManager;
            this.f10653c = accountPreferences;
        }

        @Override // nj.a
        @NotNull
        public final FcmWorker a(@NotNull Context appContext, @NotNull WorkerParameters params) {
            Intrinsics.checkNotNullParameter(appContext, "appContext");
            Intrinsics.checkNotNullParameter(params, "params");
            h hVar = this.f10651a.get();
            Intrinsics.checkNotNullExpressionValue(hVar, "get(...)");
            return new FcmWorker(appContext, params, hVar, this.f10652b, this.f10653c);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FcmWorker(@NotNull Context appContext, @NotNull WorkerParameters params, @NotNull h notificationUseCase, @NotNull hj.b appsFlyerManager, @NotNull q8.a accountPreferences) {
        super(appContext, params);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(notificationUseCase, "notificationUseCase");
        Intrinsics.checkNotNullParameter(appsFlyerManager, "appsFlyerManager");
        Intrinsics.checkNotNullParameter(accountPreferences, "accountPreferences");
        this.f10646i = params;
        this.f10647p = notificationUseCase;
        this.f10648q = appsFlyerManager;
        this.f10649r = accountPreferences;
        this.f10650s = new xq.a();
    }

    @Override // androidx.work.rxjava3.RxWorker, androidx.work.d
    public final void c() {
        super.c();
        this.f10650s.d();
        this.f10647p.dispose();
    }

    /* JADX WARN: Type inference failed for: r1v8, types: [nj.c] */
    @Override // androidx.work.rxjava3.RxWorker
    @NotNull
    public final p<d.a> g() {
        String str;
        wq.d dVar;
        String str2;
        WorkerParameters workerParameters = this.f10646i;
        Object obj = workerParameters.f5970b.f5991a.get("message data");
        String str3 = null;
        if (obj instanceof String) {
            str = (String) obj;
        } else {
            str = null;
        }
        Object obj2 = workerParameters.f5970b.f5991a.get("registration token");
        if (obj2 instanceof String) {
            str3 = (String) obj2;
        }
        a.h hVar = ar.a.f6228c;
        a.i iVar = ar.a.f6229d;
        h hVar2 = this.f10647p;
        if (str != null) {
            vt.a.f33658a.a("FcmWorker :: handleMessage", new Object[0]);
            oj.a aVar = (oj.a) new jh.h().d(oj.a.class, str);
            this.f10648q.j();
            String str4 = "";
            if (Intrinsics.a(aVar.g(), "PAYMENT_COMPLETION")) {
                String a10 = aVar.a();
                if (a10 == null) {
                    str2 = "";
                } else {
                    str2 = a10;
                }
                i(str2, a0.a.l("https://www.uniqlo.com/uq/jp/member?payComplete=true&title=", aVar.h(), "&body=", aVar.a()), null, aVar.h(), "", null, aVar.c());
                hVar2.r1(aVar.a());
                m f10 = p.f(new d.a.c());
                Intrinsics.checkNotNullExpressionValue(f10, "just(...)");
                return f10;
            }
            if (aVar.e() != null && aVar.f() != null) {
                String f11 = aVar.f();
                String i10 = aVar.i();
                if (i10 != null) {
                    str4 = i10;
                }
                f0 A3 = hVar2.A3(f11, str4);
                nj.d dVar2 = new nj.d(this, aVar);
                A3.getClass();
                q0 q0Var = new q0(new l(new f0(A3, dVar2), iVar, e.f24442a, hVar));
                Intrinsics.checkNotNullExpressionValue(q0Var, "fromObservable(...)");
                return q0Var;
            }
            m f12 = p.f(new d.a.C0058a());
            Intrinsics.checkNotNullExpressionValue(f12, "just(...)");
            return f12;
        }
        if (str3 != null) {
            s L0 = hVar2.L0(str3);
            if (!c.a(this.f10649r)) {
                dVar = hVar2.M2(str3, true);
            } else {
                dVar = f.f12276a;
                Intrinsics.checkNotNullExpressionValue(dVar, "complete(...)");
            }
            t tVar = new t(new r(L0.c(dVar), new a.l(new wq.d() { // from class: nj.b
                @Override // wq.d
                public final void b(wq.c it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    new d.a.C0058a();
                }
            })).h(new nj.f(str3), iVar, hVar, hVar), new yq.l() { // from class: nj.c
                @Override // yq.l
                public final Object get() {
                    return new d.a.c();
                }
            });
            Intrinsics.checkNotNullExpressionValue(tVar, "toSingle(...)");
            return tVar;
        }
        m f13 = p.f(new d.a.C0058a());
        Intrinsics.checkNotNullExpressionValue(f13, "just(...)");
        return f13;
    }

    public final void h(Notification notification) {
        Context context = this.f5993a;
        Object systemService = context.getSystemService("notification");
        Intrinsics.d(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        NotificationManager notificationManager = (NotificationManager) systemService;
        notificationManager.createNotificationChannel(new NotificationChannel(context.getString(R.string.default_notification_channel_id), context.getString(R.string.text_app_notification_default_channel), 3));
        notificationManager.notify((int) System.currentTimeMillis(), notification);
    }

    public final void i(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        String str8;
        Context context = this.f5993a;
        Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage("com.uniqlo.sg.catalogue");
        if (launchIntentForPackage != null) {
            if (o0.f(str2)) {
                launchIntentForPackage.setData(Uri.parse(str2));
                launchIntentForPackage.putExtra("messageId", str3);
                launchIntentForPackage.putExtra("messageDeliveryId", str5);
                launchIntentForPackage.putExtra("delivery_id_type", str7);
                Intrinsics.checkNotNullExpressionValue(context, "getApplicationContext(...)");
                Map<Integer, String> map = d0.f22509a;
                Intrinsics.checkNotNullParameter(launchIntentForPackage, "<this>");
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter("sp_key", "key");
                launchIntentForPackage.putExtra("sp_key", PendingIntent.getActivity(context, 0, new Intent(), 67108864));
            }
            launchIntentForPackage.addFlags(32768);
        } else {
            launchIntentForPackage = null;
        }
        PendingIntent activity = PendingIntent.getActivity(context, 0, launchIntentForPackage, 1140850688);
        String string = context.getString(R.string.default_notification_channel_id);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        Uri defaultUri = RingtoneManager.getDefaultUri(2);
        RemoteViews remoteViews = new RemoteViews(context.getPackageName(), R.layout.push_collapsed);
        if (str4 == null) {
            str8 = context.getString(R.string.text_app_notification_title);
            Intrinsics.checkNotNullExpressionValue(str8, "getString(...)");
        } else {
            str8 = str4;
        }
        remoteViews.setTextViewText(R.id.push_collapsed_title, str8);
        remoteViews.setTextViewText(R.id.push_collapsed_message, str);
        RemoteViews remoteViews2 = new RemoteViews(context.getPackageName(), R.layout.push_expanded);
        if (str4 == null) {
            str4 = context.getString(R.string.text_app_notification_title);
            Intrinsics.checkNotNullExpressionValue(str4, "getString(...)");
        }
        remoteViews2.setTextViewText(R.id.push_expanded_title, str4);
        remoteViews2.setTextViewText(R.id.push_expanded_message, str);
        h0.m mVar = new h0.m(context, string);
        mVar.u.icon = R.drawable.ic_notification;
        mVar.e(new n());
        mVar.f15029q = remoteViews;
        mVar.f15030r = remoteViews2;
        mVar.c(true);
        mVar.d(defaultUri);
        mVar.f15020g = activity;
        Intrinsics.checkNotNullExpressionValue(mVar, "setContentIntent(...)");
        if (o0.f(str6)) {
            v<Bitmap> m4 = lj.h.e(context).m();
            m4.N = str6;
            m4.P = true;
            m4.K(new b(remoteViews, remoteViews2, this, mVar));
            return;
        }
        Notification a10 = mVar.a();
        Intrinsics.checkNotNullExpressionValue(a10, "build(...)");
        h(a10);
    }

    /* compiled from: FcmWorker.kt */
    /* loaded from: classes2.dex */
    public static final class b extends e7.c<Bitmap> {

        /* renamed from: d, reason: collision with root package name */
        public final /* synthetic */ RemoteViews f10654d;

        /* renamed from: e, reason: collision with root package name */
        public final /* synthetic */ RemoteViews f10655e;

        /* renamed from: f, reason: collision with root package name */
        public final /* synthetic */ FcmWorker f10656f;

        /* renamed from: i, reason: collision with root package name */
        public final /* synthetic */ h0.m f10657i;

        public b(RemoteViews remoteViews, RemoteViews remoteViews2, FcmWorker fcmWorker, h0.m mVar) {
            this.f10654d = remoteViews;
            this.f10655e = remoteViews2;
            this.f10656f = fcmWorker;
            this.f10657i = mVar;
        }

        @Override // e7.h
        public final void d(Object obj, f7.b bVar) {
            Bitmap resource = (Bitmap) obj;
            Intrinsics.checkNotNullParameter(resource, "resource");
            this.f10654d.setImageViewBitmap(R.id.push_collapsed_image, resource);
            this.f10655e.setImageViewBitmap(R.id.push_expanded_image, resource);
            Notification a10 = this.f10657i.a();
            Intrinsics.checkNotNullExpressionValue(a10, "build(...)");
            this.f10656f.h(a10);
        }

        @Override // e7.c, e7.h
        public final void f(Drawable drawable) {
            vt.a.f33658a.a("FcmWorker :: Load image failed", new Object[0]);
            Notification a10 = this.f10657i.a();
            Intrinsics.checkNotNullExpressionValue(a10, "build(...)");
            this.f10656f.h(a10);
        }

        @Override // e7.h
        public final void j(Drawable drawable) {
        }
    }
}
