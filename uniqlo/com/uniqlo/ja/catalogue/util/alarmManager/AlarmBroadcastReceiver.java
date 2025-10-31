package com.uniqlo.ja.catalogue.util.alarmManager;

import an.z0;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: AlarmBroadcastReceiver.kt */
@Metadata
/* loaded from: classes2.dex */
public final class AlarmBroadcastReceiver extends BroadcastReceiver {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final z0 f10817a;

    public AlarmBroadcastReceiver(@NotNull z0 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.f10817a = listener;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        String str;
        if (intent != null) {
            str = intent.getAction();
        } else {
            str = null;
        }
        this.f10817a.d(String.valueOf(str));
    }
}
