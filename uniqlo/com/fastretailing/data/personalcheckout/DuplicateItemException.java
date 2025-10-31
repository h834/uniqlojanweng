package com.fastretailing.data.personalcheckout;

import kotlin.Metadata;

/* compiled from: StoreModeException.kt */
@Metadata
/* loaded from: classes.dex */
public final class DuplicateItemException extends IllegalStateException {
    public DuplicateItemException() {
        this(null, 3);
    }

    public DuplicateItemException(String str, int i10) {
        super((i10 & 1) != 0 ? null : str, null);
    }
}
