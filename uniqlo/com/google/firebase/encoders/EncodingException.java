package com.google.firebase.encoders;

import androidx.annotation.NonNull;

/* loaded from: classes2.dex */
public final class EncodingException extends RuntimeException {
    public EncodingException(@NonNull String str) {
        super(str);
    }

    public EncodingException(@NonNull String str, @NonNull ClassCastException classCastException) {
        super(str, classCastException);
    }
}
