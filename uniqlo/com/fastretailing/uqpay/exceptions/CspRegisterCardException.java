package com.fastretailing.uqpay.exceptions;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import t9.a;

/* compiled from: CspRegisterCardException.kt */
@Metadata
/* loaded from: classes.dex */
public final class CspRegisterCardException extends CspRegisterException {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final a f8282a;

    /* renamed from: b, reason: collision with root package name */
    public final String f8283b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CspRegisterCardException(String str, @NotNull a errorCode, String str2) {
        super(str);
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        this.f8282a = errorCode;
        this.f8283b = str2;
    }
}
