package androidx.credentials.exceptions;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ClearCredentialException.kt */
@Metadata
/* loaded from: classes.dex */
public abstract class ClearCredentialException extends Exception {
    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ClearCredentialException(CharSequence charSequence, @NotNull String type) {
        super(r2);
        String str;
        Intrinsics.checkNotNullParameter(type, "type");
        if (charSequence != null) {
            str = charSequence.toString();
        } else {
            str = null;
        }
    }
}
