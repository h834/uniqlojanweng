package com.google.android.gms.common.internal;

import android.app.Activity;
import android.content.Intent;

/* compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* loaded from: classes.dex */
public final class b0 extends d0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Intent f8676a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Activity f8677b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f8678c = 2;

    public b0(Activity activity, Intent intent) {
        this.f8676a = intent;
        this.f8677b = activity;
    }

    @Override // com.google.android.gms.common.internal.d0
    public final void a() {
        Intent intent = this.f8676a;
        if (intent != null) {
            this.f8677b.startActivityForResult(intent, this.f8678c);
        }
    }
}
