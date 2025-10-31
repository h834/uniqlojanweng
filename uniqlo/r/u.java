package r;

import androidx.annotation.NonNull;
import androidx.lifecycle.k;
import java.lang.ref.WeakReference;

/* compiled from: BiometricPrompt.java */
/* loaded from: classes.dex */
public final class u implements androidx.lifecycle.q {

    /* renamed from: a, reason: collision with root package name */
    @NonNull
    public final WeakReference<w> f28935a;

    public u(@NonNull w wVar) {
        this.f28935a = new WeakReference<>(wVar);
    }

    @androidx.lifecycle.z(k.a.ON_DESTROY)
    public void resetCallback() {
        WeakReference<w> weakReference = this.f28935a;
        if (weakReference.get() != null) {
            weakReference.get().f28937e = null;
        }
    }
}
