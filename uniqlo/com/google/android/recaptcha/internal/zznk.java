package com.google.android.recaptcha.internal;

import a0.a;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.recaptcha:recaptcha@@18.5.1 */
/* loaded from: classes2.dex */
public final class zznk extends IllegalArgumentException {
    public zznk(int i10, int i11) {
        super(a.j("Unpaired surrogate at index ", i10, " of ", i11));
    }
}
