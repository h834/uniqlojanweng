package o0;

import android.hardware.fingerprint.FingerprintManager;
import androidx.lifecycle.x;
import java.lang.ref.WeakReference;
import java.security.Signature;
import javax.crypto.Cipher;
import javax.crypto.Mac;
import o0.b;
import r.r;
import r.s;
import r.w;

/* compiled from: FingerprintManagerCompat.java */
/* loaded from: classes.dex */
public final class a extends FingerprintManager.AuthenticationCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b.AbstractC0340b f25530a;

    public a(r.a aVar) {
        this.f25530a = aVar;
    }

    @Override // android.hardware.fingerprint.FingerprintManager.AuthenticationCallback
    public final void onAuthenticationError(int i10, CharSequence charSequence) {
        ((r.a) this.f25530a).f28884a.f28887c.a(i10, charSequence);
    }

    @Override // android.hardware.fingerprint.FingerprintManager.AuthenticationCallback
    public final void onAuthenticationFailed() {
        ((r.a) this.f25530a).f28884a.f28887c.b();
    }

    @Override // android.hardware.fingerprint.FingerprintManager.AuthenticationCallback
    public final void onAuthenticationHelp(int i10, CharSequence charSequence) {
        WeakReference<w> weakReference = ((w.a) ((r.a) this.f25530a).f28884a.f28887c).f28950a;
        if (weakReference.get() != null) {
            w wVar = weakReference.get();
            if (wVar.B == null) {
                wVar.B = new x<>();
            }
            w.y(wVar.B, charSequence);
        }
    }

    @Override // android.hardware.fingerprint.FingerprintManager.AuthenticationCallback
    public final void onAuthenticationSucceeded(FingerprintManager.AuthenticationResult authenticationResult) {
        s sVar;
        b.c f10 = b.a.f(b.a.b(authenticationResult));
        r.a aVar = (r.a) this.f25530a;
        aVar.getClass();
        if (f10 != null) {
            Cipher cipher = f10.f25533b;
            if (cipher != null) {
                sVar = new s(cipher);
            } else {
                Signature signature = f10.f25532a;
                if (signature != null) {
                    sVar = new s(signature);
                } else {
                    Mac mac = f10.f25534c;
                    if (mac != null) {
                        sVar = new s(mac);
                    }
                }
            }
            aVar.f28884a.f28887c.c(new r(sVar, 2));
        }
        sVar = null;
        aVar.f28884a.f28887c.c(new r(sVar, 2));
    }
}
