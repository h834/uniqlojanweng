package c1;

import android.os.Bundle;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: BeginGetCustomCredentialOption.kt */
/* loaded from: classes.dex */
public final class g extends e {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(@NotNull String id2, @NotNull String type, @NotNull Bundle candidateQueryData) {
        super(id2, type, candidateQueryData);
        boolean z10;
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(candidateQueryData, "candidateQueryData");
        if (id2.length() > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            if (type.length() > 0) {
                return;
            } else {
                throw new IllegalArgumentException("type should not be empty".toString());
            }
        }
        throw new IllegalArgumentException("id should not be empty".toString());
    }
}
