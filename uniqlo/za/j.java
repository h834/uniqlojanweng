package za;

import android.app.PendingIntent;
import androidx.annotation.NonNull;
import com.google.android.gms.tasks.Task;

/* compiled from: com.google.android.gms:play-services-auth@@20.7.0 */
/* loaded from: classes.dex */
public interface j {
    @NonNull
    Task<c> beginSignIn(@NonNull b bVar);

    @NonNull
    Task<PendingIntent> getSignInIntent(@NonNull f fVar);
}
