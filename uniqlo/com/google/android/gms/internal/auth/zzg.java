package com.google.android.gms.internal.auth;

import android.accounts.Account;
import android.os.Bundle;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.internal.a;
import com.google.android.gms.tasks.Task;
import ua.b;

/* compiled from: com.google.android.gms:play-services-auth-base@@18.0.4 */
/* loaded from: classes.dex */
public interface zzg {
    @NonNull
    /* synthetic */ a getApiKey();

    Task zza(zzbw zzbwVar);

    Task zzb(@NonNull b bVar);

    Task zzc(@NonNull Account account, @NonNull String str, Bundle bundle);

    Task zzd(@NonNull Account account);

    Task zze(@NonNull String str);
}
