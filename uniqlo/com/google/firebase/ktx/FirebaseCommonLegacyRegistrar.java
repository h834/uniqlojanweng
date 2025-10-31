package com.google.firebase.ktx;

import androidx.annotation.Keep;
import com.google.firebase.components.ComponentRegistrar;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import re.a;
import zg.f;
import zr.o;

/* compiled from: Logging.kt */
@Keep
@Metadata
/* loaded from: classes2.dex */
public final class FirebaseCommonLegacyRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    @NotNull
    public List<a<?>> getComponents() {
        return o.b(f.a("fire-core-ktx", "21.0.0"));
    }
}
