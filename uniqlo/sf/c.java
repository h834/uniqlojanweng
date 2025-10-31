package sf;

import ag.m;
import android.app.Activity;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.List;
import mp.t;
import qf.p;

/* compiled from: FirebaseInAppMessagingDisplay.java */
/* loaded from: classes2.dex */
public final class c implements View.OnClickListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ eg.a f30776a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Activity f30777b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ a f30778c;

    public c(a aVar, eg.a aVar2, Activity activity) {
        this.f30778c = aVar;
        this.f30776a = aVar2;
        this.f30777b = activity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        boolean z10;
        boolean z11;
        String scheme;
        a aVar = this.f30778c;
        p pVar = aVar.f30768s;
        eg.a aVar2 = this.f30776a;
        if (pVar != null) {
            t.D("Calling callback for click action");
            m mVar = (m) aVar.f30768s;
            if (mVar.f927g.a()) {
                if (aVar2.f12911a == null) {
                    mVar.f(p.a.CLICK);
                } else {
                    t.z("Attempting to record: message click to metrics logger");
                    kq.c cVar = new kq.c(new i2.e(5, mVar, aVar2));
                    if (!mVar.f929j) {
                        mVar.b();
                    }
                    m.e(cVar.f(), mVar.f923c.f952a);
                }
            } else {
                mVar.c("message click to metrics logger");
                new TaskCompletionSource().getTask();
            }
        }
        Uri parse = Uri.parse(aVar2.f12911a);
        if (parse != null && (scheme = parse.getScheme()) != null && (scheme.equalsIgnoreCase("http") || scheme.equalsIgnoreCase("https"))) {
            z10 = true;
        } else {
            z10 = false;
        }
        Activity activity = this.f30777b;
        if (z10) {
            Intent intent = new Intent("android.support.customtabs.action.CustomTabsService");
            intent.setPackage("com.android.chrome");
            List<ResolveInfo> queryIntentServices = activity.getPackageManager().queryIntentServices(intent, 0);
            if (queryIntentServices != null && !queryIntentServices.isEmpty()) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (z11) {
                Intent intent2 = new Intent("android.intent.action.VIEW");
                if (!intent2.hasExtra("android.support.customtabs.extra.SESSION")) {
                    Bundle bundle = new Bundle();
                    h0.d.b(bundle, "android.support.customtabs.extra.SESSION", null);
                    intent2.putExtras(bundle);
                }
                intent2.putExtra("android.support.customtabs.extra.EXTRA_ENABLE_INSTANT_APPS", true);
                intent2.putExtras(new Bundle());
                intent2.putExtra("androidx.browser.customtabs.extra.SHARE_STATE", 0);
                intent2.addFlags(1073741824);
                intent2.addFlags(268435456);
                intent2.setData(parse);
                j0.a.startActivity(activity, intent2, null);
                aVar.a(activity);
                aVar.f30767r = null;
                aVar.f30768s = null;
            }
        }
        Intent intent3 = new Intent("android.intent.action.VIEW", parse);
        ResolveInfo resolveActivity = activity.getPackageManager().resolveActivity(intent3, 0);
        intent3.addFlags(1073741824);
        intent3.addFlags(268435456);
        if (resolveActivity != null) {
            activity.startActivity(intent3);
        } else {
            t.C("Device cannot resolve intent for: android.intent.action.VIEW");
        }
        aVar.a(activity);
        aVar.f30767r = null;
        aVar.f30768s = null;
    }
}
