package com.fastretailing.data.product;

import kotlin.Metadata;

/* compiled from: InvalidProductException.kt */
@Metadata
/* loaded from: classes.dex */
public final class InvalidProductException extends IllegalStateException {
    public InvalidProductException() {
        this(null, 3);
    }

    public InvalidProductException(String str, int i10) {
        super((i10 & 1) != 0 ? null : str, null);
    }
}
