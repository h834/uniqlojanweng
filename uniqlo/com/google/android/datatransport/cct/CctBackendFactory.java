package com.google.android.datatransport.cct;

import androidx.annotation.Keep;
import ca.b;
import fa.d;
import fa.h;
import fa.m;

@Keep
/* loaded from: classes.dex */
public class CctBackendFactory implements d {
    @Override // fa.d
    public m create(h hVar) {
        return new b(hVar.a(), hVar.d(), hVar.c());
    }
}
