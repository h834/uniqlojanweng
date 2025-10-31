package com.google.android.gms.common.internal;

import android.content.Intent;

/* compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* loaded from: classes.dex */
public final class c0 extends d0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Intent f8681a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.google.android.gms.common.api.internal.i f8682b;

    public c0(Intent intent, com.google.android.gms.common.api.internal.i iVar) {
        this.f8681a = intent;
        this.f8682b = iVar;
    }

    @Override // com.google.android.gms.common.internal.d0
    public final void a() {
        Intent intent = this.f8681a;
        if (intent != null) {
            this.f8682b.startActivityForResult(intent, 2);
        }
    }
}
