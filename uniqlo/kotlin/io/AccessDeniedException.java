package kotlin.io;

import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Exceptions.kt */
@Metadata
/* loaded from: classes2.dex */
public final class AccessDeniedException extends FileSystemException {
    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public AccessDeniedException(File file, File file2, String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        super(file, file2, str);
        file2 = (i10 & 2) != 0 ? null : file2;
        str = (i10 & 4) != 0 ? null : str;
        Intrinsics.checkNotNullParameter(file, "file");
    }
}
