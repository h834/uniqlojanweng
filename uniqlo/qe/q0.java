package qe;

import android.app.Activity;
import android.util.Log;
import androidx.annotation.NonNull;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.auth.FirebaseAuth;

/* compiled from: com.google.firebase:firebase-auth@@23.1.0 */
/* loaded from: classes2.dex */
public final class q0 implements OnFailureListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FirebaseAuth f28423a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f28424b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Activity f28425c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f28426d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f28427e = false;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ o0 f28428f;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ TaskCompletionSource f28429i;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ c f28430p;

    public q0(c cVar, FirebaseAuth firebaseAuth, String str, Activity activity, boolean z10, o0 o0Var, TaskCompletionSource taskCompletionSource) {
        this.f28423a = firebaseAuth;
        this.f28424b = str;
        this.f28425c = activity;
        this.f28426d = z10;
        this.f28428f = o0Var;
        this.f28429i = taskCompletionSource;
        this.f28430p = cVar;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(@NonNull Exception exc) {
        c cVar = c.f28338b;
        Log.e("c", "Failed to get reCAPTCHA enterprise token: " + exc.getMessage() + "\n\n Using fallback methods.");
        if (this.f28423a.g().c()) {
            this.f28430p.b(this.f28423a, this.f28424b, this.f28425c, this.f28426d, this.f28427e, this.f28428f, this.f28429i);
        } else {
            this.f28429i.setResult(new w0(null, null, null));
        }
    }
}
