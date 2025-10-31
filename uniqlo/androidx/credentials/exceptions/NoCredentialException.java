package androidx.credentials.exceptions;

import kotlin.Metadata;

/* compiled from: NoCredentialException.kt */
@Metadata
/* loaded from: classes.dex */
public final class NoCredentialException extends GetCredentialException {
    public NoCredentialException() {
        super(null, "android.credentials.GetCredentialException.TYPE_NO_CREDENTIAL");
    }
}
