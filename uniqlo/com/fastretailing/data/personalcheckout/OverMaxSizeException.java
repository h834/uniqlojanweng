package com.fastretailing.data.personalcheckout;

import kotlin.Metadata;

/* compiled from: StoreModeException.kt */
@Metadata
/* loaded from: classes.dex */
public final class OverMaxSizeException extends IllegalStateException {
    public OverMaxSizeException() {
        this(null, 3);
    }

    public OverMaxSizeException(String str, int i10) {
        super((i10 & 1) != 0 ? null : str, null);
    }
}
