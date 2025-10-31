package androidx.media.session;

import a0.f;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Messenger;
import android.os.RemoteException;
import android.support.v4.media.MediaBrowserCompat;
import android.util.Log;
import java.util.List;

/* loaded from: classes.dex */
public class MediaButtonReceiver extends BroadcastReceiver {

    /* loaded from: classes.dex */
    public static class a extends MediaBrowserCompat.c {

        /* renamed from: c, reason: collision with root package name */
        public final Context f3864c;

        /* renamed from: d, reason: collision with root package name */
        public final Intent f3865d;

        /* renamed from: e, reason: collision with root package name */
        public final BroadcastReceiver.PendingResult f3866e;

        /* renamed from: f, reason: collision with root package name */
        public MediaBrowserCompat f3867f;

        public a(Context context, Intent intent, BroadcastReceiver.PendingResult pendingResult) {
            this.f3864c = context;
            this.f3865d = intent;
            this.f3866e = pendingResult;
        }

        public final void a() {
            Messenger messenger;
            MediaBrowserCompat.f fVar = this.f3867f.f1944a;
            MediaBrowserCompat.h hVar = fVar.f1957f;
            if (hVar != null && (messenger = fVar.f1958g) != null) {
                try {
                    hVar.a(7, null, messenger);
                } catch (RemoteException unused) {
                    Log.i("MediaBrowserCompat", "Remote error unregistering client messenger.");
                }
            }
            fVar.f1953b.disconnect();
            this.f3866e.finish();
        }
    }

    public static ComponentName a(Context context, String str) {
        PackageManager packageManager = context.getPackageManager();
        Intent intent = new Intent(str);
        intent.setPackage(context.getPackageName());
        List<ResolveInfo> queryIntentServices = packageManager.queryIntentServices(intent, 0);
        if (queryIntentServices.size() == 1) {
            ServiceInfo serviceInfo = queryIntentServices.get(0).serviceInfo;
            return new ComponentName(serviceInfo.packageName, serviceInfo.name);
        }
        if (queryIntentServices.isEmpty()) {
            return null;
        }
        StringBuilder o10 = f.o("Expected 1 service that handles ", str, ", found ");
        o10.append(queryIntentServices.size());
        throw new IllegalStateException(o10.toString());
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (intent != null && "android.intent.action.MEDIA_BUTTON".equals(intent.getAction()) && intent.hasExtra("android.intent.extra.KEY_EVENT")) {
            ComponentName a10 = a(context, "android.intent.action.MEDIA_BUTTON");
            if (a10 != null) {
                intent.setComponent(a10);
                j0.a.startForegroundService(context, intent);
                return;
            }
            ComponentName a11 = a(context, "android.media.browse.MediaBrowserService");
            if (a11 != null) {
                BroadcastReceiver.PendingResult goAsync = goAsync();
                Context applicationContext = context.getApplicationContext();
                a aVar = new a(applicationContext, intent, goAsync);
                MediaBrowserCompat mediaBrowserCompat = new MediaBrowserCompat(applicationContext, a11, aVar);
                aVar.f3867f = mediaBrowserCompat;
                Log.d("MediaBrowserCompat", "Connecting to a MediaBrowserService.");
                mediaBrowserCompat.f1944a.f1953b.connect();
                return;
            }
            throw new IllegalStateException("Could not find any Service that handles android.intent.action.MEDIA_BUTTON or implements a media browser service.");
        }
        Log.d("MediaButtonReceiver", "Ignore unsupported intent: " + intent);
    }
}
