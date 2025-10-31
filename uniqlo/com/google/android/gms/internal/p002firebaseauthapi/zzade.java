package com.google.android.gms.internal.p002firebaseauthapi;

import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.r;
import ib.a;
import pe.o;

/* compiled from: com.google.firebase:firebase-auth@@23.1.0 */
/* loaded from: classes.dex */
public class zzade {
    private final zzadf zza;
    private final a zzb;

    public zzade(zzade zzadeVar) {
        this(zzadeVar.zza, zzadeVar.zzb);
    }

    public final void zza(String str) {
        try {
            this.zza.zza(str);
        } catch (RemoteException e10) {
            this.zzb.b(e10, "RemoteException when sending auto retrieval timeout response.", new Object[0]);
        }
    }

    public void zzb(String str) {
        try {
            this.zza.zzb(str);
        } catch (RemoteException e10) {
            this.zzb.b(e10, "RemoteException when sending send verification code response.", new Object[0]);
        }
    }

    public final void zzc(String str) {
        try {
            this.zza.zzc(str);
        } catch (RemoteException e10) {
            this.zzb.b(e10, "RemoteException when sending set account info response.", new Object[0]);
        }
    }

    public final void zza(zzafl zzaflVar) {
        try {
            this.zza.zza(zzaflVar);
        } catch (RemoteException e10) {
            this.zzb.b(e10, "RemoteException when sending create auth uri response.", new Object[0]);
        }
    }

    public final void zzb() {
        try {
            this.zza.zzb();
        } catch (RemoteException e10) {
            this.zzb.b(e10, "RemoteException when sending email verification response.", new Object[0]);
        }
    }

    public final void zzc() {
        try {
            this.zza.zzc();
        } catch (RemoteException e10) {
            this.zzb.b(e10, "RemoteException when setting FirebaseUI Version", new Object[0]);
        }
    }

    public zzade(zzadf zzadfVar, a aVar) {
        r.j(zzadfVar);
        this.zza = zzadfVar;
        r.j(aVar);
        this.zzb = aVar;
    }

    public final void zza() {
        try {
            this.zza.zza();
        } catch (RemoteException e10) {
            this.zzb.b(e10, "RemoteException when sending delete account response.", new Object[0]);
        }
    }

    public final void zza(zzzi zzziVar) {
        try {
            this.zza.zza(zzziVar);
        } catch (RemoteException e10) {
            this.zzb.b(e10, "RemoteException when sending failure result with credential", new Object[0]);
        }
    }

    public final void zza(zzzl zzzlVar) {
        try {
            this.zza.zza(zzzlVar);
        } catch (RemoteException e10) {
            this.zzb.b(e10, "RemoteException when sending failure result for mfa", new Object[0]);
        }
    }

    public final void zza(Status status, o oVar) {
        try {
            this.zza.zza(status, oVar);
        } catch (RemoteException e10) {
            this.zzb.b(e10, "RemoteException when sending failure result.", new Object[0]);
        }
    }

    public void zza(Status status) {
        try {
            this.zza.zza(status);
        } catch (RemoteException e10) {
            this.zzb.b(e10, "RemoteException when sending failure result.", new Object[0]);
        }
    }

    public final void zza(zzagh zzaghVar) {
        try {
            this.zza.zza(zzaghVar);
        } catch (RemoteException e10) {
            this.zzb.b(e10, "RemoteException when sending Play Integrity Producer project response.", new Object[0]);
        }
    }

    public final void zza(zzagm zzagmVar) {
        try {
            this.zza.zza(zzagmVar);
        } catch (RemoteException e10) {
            this.zzb.b(e10, "RemoteException when sending get recaptcha config response.", new Object[0]);
        }
    }

    public final void zza(zzagl zzaglVar, zzage zzageVar) {
        try {
            this.zza.zza(zzaglVar, zzageVar);
        } catch (RemoteException e10) {
            this.zzb.b(e10, "RemoteException when sending get token and account info user response", new Object[0]);
        }
    }

    public final void zza(zzagv zzagvVar) {
        try {
            this.zza.zza(zzagvVar);
        } catch (RemoteException e10) {
            this.zzb.b(e10, "RemoteException when sending password reset response.", new Object[0]);
        }
    }

    public final void zza(zzaha zzahaVar) {
        try {
            this.zza.zza(zzahaVar);
        } catch (RemoteException e10) {
            this.zzb.b(e10, "RemoteException when sending revoke token response.", new Object[0]);
        }
    }

    public final void zza(zzahh zzahhVar) {
        try {
            this.zza.zza(zzahhVar);
        } catch (RemoteException e10) {
            this.zzb.b(e10, "RemoteException when sending start mfa enrollment response.", new Object[0]);
        }
    }

    public final void zza(zzagl zzaglVar) {
        try {
            this.zza.zza(zzaglVar);
        } catch (RemoteException e10) {
            this.zzb.b(e10, "RemoteException when sending token result.", new Object[0]);
        }
    }

    public final void zza(o oVar) {
        try {
            this.zza.zza(oVar);
        } catch (RemoteException e10) {
            this.zzb.b(e10, "RemoteException when sending verification completed response.", new Object[0]);
        }
    }
}
