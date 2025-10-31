package com.google.android.play.core.integrity;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import com.google.android.gms.tasks.TaskCompletionSource;
import vd.a0;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.play:integrity@@1.3.0 */
/* loaded from: classes2.dex */
public final class be extends a0 {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ Context f9736a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ bn f9737b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public be(bn bnVar, TaskCompletionSource taskCompletionSource, Context context) {
        super(taskCompletionSource);
        this.f9737b = bnVar;
        this.f9736a = context;
    }

    @Override // vd.a0
    public final void b() {
        TaskCompletionSource taskCompletionSource;
        int i10;
        PackageInfo packageInfo;
        ApplicationInfo applicationInfo;
        Context context = this.f9736a;
        taskCompletionSource = this.f9737b.f9763d;
        vd.z zVar = vd.e.f33367a;
        try {
            packageInfo = context.getPackageManager().getPackageInfo("com.android.vending", 64);
            applicationInfo = packageInfo.applicationInfo;
        } catch (PackageManager.NameNotFoundException unused) {
        }
        if (applicationInfo != null && applicationInfo.enabled && vd.e.a(packageInfo.signatures)) {
            i10 = packageInfo.versionCode;
            taskCompletionSource.trySetResult(Integer.valueOf(i10));
        }
        i10 = 0;
        taskCompletionSource.trySetResult(Integer.valueOf(i10));
    }
}
