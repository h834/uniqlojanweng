package sa;

import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Iterator;

/* compiled from: com.google.android.gms:play-services-analytics-impl@@17.0.1 */
/* loaded from: classes.dex */
public final class k implements Application.ActivityLifecycleCallbacks {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a f30662a;

    public k(a aVar) {
        this.f30662a = aVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:59:0x0140, code lost:
    
        if (android.text.TextUtils.isEmpty(r4) != false) goto L63;
     */
    @Override // android.app.Application.ActivityLifecycleCallbacks
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onActivityStarted(Activity activity) {
        String str;
        String str2;
        Iterator it = this.f30662a.f30641g.iterator();
        while (it.hasNext()) {
            z zVar = (z) it.next();
            if (zVar.f30693b == 0) {
                ((mp.t) zVar.zzC()).getClass();
                if (SystemClock.elapsedRealtime() >= Math.max(1000L, zVar.f30694c) + zVar.f30696e) {
                    zVar.f30695d = true;
                }
            }
            zVar.f30693b++;
            if (zVar.f30692a) {
                Intent intent = activity.getIntent();
                f fVar = zVar.f30697f;
                if (intent != null) {
                    Uri data = intent.getData();
                    fVar.getClass();
                    if (data != null && !data.isOpaque()) {
                        String queryParameter = data.getQueryParameter("referrer");
                        if (!TextUtils.isEmpty(queryParameter)) {
                            String valueOf = String.valueOf(queryParameter);
                            if (valueOf.length() != 0) {
                                str2 = "http://hostname/?".concat(valueOf);
                            } else {
                                str2 = new String("http://hostname/?");
                            }
                            Uri parse = Uri.parse(str2);
                            String queryParameter2 = parse.getQueryParameter("utm_id");
                            HashMap hashMap = fVar.f30649b;
                            if (queryParameter2 != null) {
                                hashMap.put("&ci", queryParameter2);
                            }
                            String queryParameter3 = parse.getQueryParameter("anid");
                            if (queryParameter3 != null) {
                                hashMap.put("&anid", queryParameter3);
                            }
                            String queryParameter4 = parse.getQueryParameter("utm_campaign");
                            if (queryParameter4 != null) {
                                hashMap.put("&cn", queryParameter4);
                            }
                            String queryParameter5 = parse.getQueryParameter("utm_content");
                            if (queryParameter5 != null) {
                                hashMap.put("&cc", queryParameter5);
                            }
                            String queryParameter6 = parse.getQueryParameter("utm_medium");
                            if (queryParameter6 != null) {
                                hashMap.put("&cm", queryParameter6);
                            }
                            String queryParameter7 = parse.getQueryParameter("utm_source");
                            if (queryParameter7 != null) {
                                hashMap.put("&cs", queryParameter7);
                            }
                            String queryParameter8 = parse.getQueryParameter("utm_term");
                            if (queryParameter8 != null) {
                                hashMap.put("&ck", queryParameter8);
                            }
                            String queryParameter9 = parse.getQueryParameter("dclid");
                            if (queryParameter9 != null) {
                                hashMap.put("&dclid", queryParameter9);
                            }
                            String queryParameter10 = parse.getQueryParameter("gclid");
                            if (queryParameter10 != null) {
                                hashMap.put("&gclid", queryParameter10);
                            }
                            String queryParameter11 = parse.getQueryParameter("aclid");
                            if (queryParameter11 != null) {
                                hashMap.put("&aclid", queryParameter11);
                            }
                        }
                    }
                }
                HashMap hashMap2 = new HashMap();
                hashMap2.put("&t", "screenview");
                fVar.getClass();
                fVar.C("&cd", activity.getClass().getCanonicalName());
                if (TextUtils.isEmpty((CharSequence) hashMap2.get("&dr"))) {
                    Intent intent2 = activity.getIntent();
                    if (intent2 != null) {
                        str = intent2.getStringExtra("android.intent.extra.REFERRER_NAME");
                    }
                    str = null;
                    if (!TextUtils.isEmpty(str)) {
                        hashMap2.put("&dr", str);
                    }
                }
                fVar.h(hashMap2);
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        Iterator it = this.f30662a.f30641g.iterator();
        while (it.hasNext()) {
            z zVar = (z) it.next();
            int i10 = zVar.f30693b - 1;
            zVar.f30693b = i10;
            int max = Math.max(0, i10);
            zVar.f30693b = max;
            if (max == 0) {
                ((mp.t) zVar.zzC()).getClass();
                zVar.f30696e = SystemClock.elapsedRealtime();
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }
}
