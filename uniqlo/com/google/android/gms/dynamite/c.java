package com.google.android.gms.dynamite;

import android.content.Context;
import com.google.android.gms.dynamite.DynamiteModule;

/* compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* loaded from: classes.dex */
public final class c implements DynamiteModule.a {
    @Override // com.google.android.gms.dynamite.DynamiteModule.a
    public final DynamiteModule.a.b a(Context context, String str, DynamiteModule.a.InterfaceC0108a interfaceC0108a) {
        int a10;
        DynamiteModule.a.b bVar = new DynamiteModule.a.b();
        int b9 = interfaceC0108a.b(context, str);
        bVar.f8823a = b9;
        int i10 = 1;
        int i11 = 0;
        if (b9 != 0) {
            a10 = interfaceC0108a.a(context, str, false);
            bVar.f8824b = a10;
        } else {
            a10 = interfaceC0108a.a(context, str, true);
            bVar.f8824b = a10;
        }
        int i12 = bVar.f8823a;
        if (i12 == 0) {
            if (a10 == 0) {
                i10 = 0;
                bVar.f8825c = i10;
                return bVar;
            }
        } else {
            i11 = i12;
        }
        if (i11 >= a10) {
            i10 = -1;
        }
        bVar.f8825c = i10;
        return bVar;
    }
}
