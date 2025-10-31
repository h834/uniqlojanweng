package r;

import android.security.identity.IdentityCredential;
import androidx.annotation.NonNull;
import java.security.Signature;
import javax.crypto.Cipher;
import javax.crypto.Mac;

/* compiled from: BiometricPrompt.java */
/* loaded from: classes.dex */
public final class s {

    /* renamed from: a, reason: collision with root package name */
    public final Signature f28927a;

    /* renamed from: b, reason: collision with root package name */
    public final Cipher f28928b;

    /* renamed from: c, reason: collision with root package name */
    public final Mac f28929c;

    /* renamed from: d, reason: collision with root package name */
    public final IdentityCredential f28930d;

    public s(@NonNull Signature signature) {
        this.f28927a = signature;
        this.f28928b = null;
        this.f28929c = null;
        this.f28930d = null;
    }

    public s(@NonNull Cipher cipher) {
        this.f28927a = null;
        this.f28928b = cipher;
        this.f28929c = null;
        this.f28930d = null;
    }

    public s(@NonNull Mac mac) {
        this.f28927a = null;
        this.f28928b = null;
        this.f28929c = mac;
        this.f28930d = null;
    }

    public s(@NonNull IdentityCredential identityCredential) {
        this.f28927a = null;
        this.f28928b = null;
        this.f28929c = null;
        this.f28930d = identityCredential;
    }
}
