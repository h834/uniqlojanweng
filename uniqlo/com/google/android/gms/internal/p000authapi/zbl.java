package com.google.android.gms.internal.p000authapi;

import android.app.PendingIntent;
import com.google.android.gms.auth.api.credentials.Credential;
import com.google.android.gms.auth.api.credentials.HintRequest;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.d;
import com.google.android.gms.common.api.e;
import wa.a;

/* compiled from: com.google.android.gms:play-services-auth@@20.7.0 */
/* loaded from: classes.dex */
public final class zbl {
    public final e<Status> delete(d dVar, Credential credential) {
        if (dVar != null) {
            if (credential != null) {
                return dVar.b(new zbi(this, dVar, credential));
            }
            throw new NullPointerException("credential must not be null");
        }
        throw new NullPointerException("client must not be null");
    }

    public final e<Status> disableAutoSignIn(d dVar) {
        if (dVar != null) {
            return dVar.b(new zbj(this, dVar));
        }
        throw new NullPointerException("client must not be null");
    }

    public final PendingIntent getHintPickerIntent(d dVar, HintRequest hintRequest) {
        if (dVar != null) {
            if (hintRequest != null) {
                a<a.C0494a> aVar = wa.a.f34123a;
                throw new UnsupportedOperationException();
            }
            throw new NullPointerException("request must not be null");
        }
        throw new NullPointerException("client must not be null");
    }

    public final e<Object> request(d dVar, ya.a aVar) {
        if (dVar != null) {
            if (aVar != null) {
                return dVar.a(new zbg(this, dVar, aVar));
            }
            throw new NullPointerException("request must not be null");
        }
        throw new NullPointerException("client must not be null");
    }

    public final e<Status> save(d dVar, Credential credential) {
        if (dVar != null) {
            if (credential != null) {
                return dVar.b(new zbh(this, dVar, credential));
            }
            throw new NullPointerException("credential must not be null");
        }
        throw new NullPointerException("client must not be null");
    }
}
