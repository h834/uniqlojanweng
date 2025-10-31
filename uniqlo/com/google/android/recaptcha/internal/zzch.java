package com.google.android.recaptcha.internal;

import android.app.Application;
import cs.a;
import es.j;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import ws.g0;
import yr.i;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.recaptcha:recaptcha@@18.5.1 */
/* loaded from: classes2.dex */
public final class zzch extends j implements Function2 {
    int zza;
    final /* synthetic */ Application zzb;
    final /* synthetic */ String zzc;
    final /* synthetic */ long zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzch(Application application, String str, long j10, a aVar) {
        super(2, aVar);
        this.zzb = application;
        this.zzc = str;
        this.zzd = j10;
    }

    @Override // es.a
    @NotNull
    public final a create(Object obj, @NotNull a aVar) {
        return new zzch(this.zzb, this.zzc, this.zzd, aVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzch) create((g0) obj, (a) obj2)).invokeSuspend(Unit.f21786a);
    }

    @Override // es.a
    public final Object invokeSuspend(@NotNull Object obj) {
        ds.a aVar = ds.a.COROUTINE_SUSPENDED;
        int i10 = this.zza;
        i.b(obj);
        if (i10 == 0) {
            zzco zzcoVar = zzco.zza;
            Application application = this.zzb;
            String str = this.zzc;
            long j10 = this.zzd;
            this.zza = 1;
            obj = zzco.zzg(application, str, j10, null, this);
            if (obj == aVar) {
                return aVar;
            }
        }
        return obj;
    }
}
