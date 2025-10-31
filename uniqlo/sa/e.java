package sa;

import androidx.annotation.NonNull;
import com.google.android.gms.common.util.VisibleForTesting;

/* compiled from: com.google.android.gms:play-services-analytics-impl@@17.0.1 */
@VisibleForTesting
@Deprecated
/* loaded from: classes.dex */
public interface e {
    @Deprecated
    void error(@NonNull String str);

    @Deprecated
    int getLogLevel();

    @Deprecated
    void verbose(@NonNull String str);

    @Deprecated
    void warn(@NonNull String str);
}
