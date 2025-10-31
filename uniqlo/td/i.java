package td;

import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.internal.p002firebaseauthapi.zzadk;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.auth.internal.GenericIdpActivity;
import java.util.List;

/* compiled from: com.google.android.play:review@@2.0.1 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i implements OnCompleteListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31655a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f31656b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f31657c;

    public /* synthetic */ i(int i10, Object obj, Object obj2) {
        this.f31655a = i10;
        this.f31657c = obj;
        this.f31656b = obj2;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        boolean z10;
        boolean z11;
        switch (this.f31655a) {
            case 0:
                q qVar = (q) this.f31657c;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.f31656b;
                synchronized (qVar.f31673f) {
                    qVar.f31672e.remove(taskCompletionSource);
                }
                return;
            case 1:
                vd.d dVar = (vd.d) this.f31657c;
                TaskCompletionSource taskCompletionSource2 = (TaskCompletionSource) this.f31656b;
                synchronized (dVar.f33358f) {
                    dVar.f33357e.remove(taskCompletionSource2);
                }
                return;
            default:
                GenericIdpActivity genericIdpActivity = (GenericIdpActivity) this.f31657c;
                String str = (String) this.f31656b;
                if (genericIdpActivity.getPackageManager().resolveActivity(new Intent("android.intent.action.VIEW"), 0) != null) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (z10) {
                    List<ResolveInfo> queryIntentServices = genericIdpActivity.getPackageManager().queryIntentServices(new Intent("android.support.customtabs.action.CustomTabsService"), 0);
                    if (queryIntentServices != null && !queryIntentServices.isEmpty()) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (z11) {
                        Intent intent = new Intent("android.intent.action.VIEW");
                        if (!intent.hasExtra("android.support.customtabs.extra.SESSION")) {
                            Bundle bundle = new Bundle();
                            h0.d.b(bundle, "android.support.customtabs.extra.SESSION", null);
                            intent.putExtras(bundle);
                        }
                        intent.putExtra("android.support.customtabs.extra.EXTRA_ENABLE_INSTANT_APPS", true);
                        intent.putExtras(new Bundle());
                        intent.putExtra("androidx.browser.customtabs.extra.SHARE_STATE", 0);
                        Log.i("GenericIdpActivity", "Opening IDP Sign In link in a custom chrome tab.");
                        intent.setData((Uri) task.getResult());
                        j0.a.startActivity(genericIdpActivity, intent, null);
                        return;
                    }
                    Intent intent2 = new Intent("android.intent.action.VIEW", (Uri) task.getResult());
                    intent2.putExtra("com.android.browser.application_id", str);
                    Log.i("GenericIdpActivity", "Opening IDP Sign In link in a browser window.");
                    intent2.addFlags(1073741824);
                    intent2.addFlags(268435456);
                    genericIdpActivity.startActivity(intent2);
                    return;
                }
                Log.e("GenericIdpActivity", "Device cannot resolve intent for: android.intent.action.VIEW");
                zzadk.zzb(genericIdpActivity, str);
                return;
        }
    }
}
