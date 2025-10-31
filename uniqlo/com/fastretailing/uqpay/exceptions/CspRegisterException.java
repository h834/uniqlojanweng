package com.fastretailing.uqpay.exceptions;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.r;
import org.jetbrains.annotations.NotNull;
import zr.o;

/* compiled from: CspRegisterException.kt */
@Metadata
/* loaded from: classes.dex */
public abstract class CspRegisterException extends Exception {
    public CspRegisterException(String str) {
        super(str);
    }

    @NotNull
    public final List<String> a() {
        String message = getMessage();
        if (message == null) {
            message = "";
        }
        int x10 = r.x(message, "[", 0, false, 6);
        int x11 = r.x(message, "]", 0, false, 6);
        if (x10 >= 0 && x11 >= 0 && x10 < x11) {
            String substring = message.substring(x10 + 1, x11);
            Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
            return r.L(substring, new String[]{","});
        }
        return o.b("");
    }
}
