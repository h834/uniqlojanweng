package qe;

import android.util.Base64;
import android.util.Log;
import com.facebook.stetho.common.Utf8Charset;
import com.google.android.gms.internal.p002firebaseauthapi.zzagh;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.android.play.core.integrity.IntegrityManager;
import com.google.android.play.core.integrity.IntegrityTokenRequest;
import com.google.android.play.core.integrity.IntegrityTokenResponse;
import java.security.MessageDigest;

/* compiled from: com.google.firebase:firebase-auth@@23.1.0 */
/* loaded from: classes2.dex */
public final class s0 implements Continuation<zzagh, Task<IntegrityTokenResponse>> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f28436a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ IntegrityManager f28437b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ c f28438c;

    public s0(c cVar, String str, IntegrityManager integrityManager) {
        this.f28436a = str;
        this.f28437b = integrityManager;
        this.f28438c = cVar;
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final /* synthetic */ Task<IntegrityTokenResponse> then(Task<zzagh> task) {
        if (task.isSuccessful()) {
            this.f28438c.f28339a = task.getResult().zza();
            return this.f28437b.requestIntegrityToken(IntegrityTokenRequest.builder().setCloudProjectNumber(Long.parseLong(task.getResult().zza())).setNonce(new String(Base64.encode(MessageDigest.getInstance("SHA-256").digest(this.f28436a.getBytes(Utf8Charset.NAME)), 11))).build());
        }
        c cVar = c.f28338b;
        Log.e("c", "Problem retrieving Play Integrity producer project:  " + task.getException().getMessage());
        return Tasks.forException(task.getException());
    }
}
