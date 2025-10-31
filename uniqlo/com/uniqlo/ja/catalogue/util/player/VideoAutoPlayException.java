package com.uniqlo.ja.catalogue.util.player;

import androidx.media3.datasource.HttpDataSource;
import com.facebook.stetho.websocket.CloseCodes;
import e2.d;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: VideoAutoPlayException.kt */
@Metadata
/* loaded from: classes2.dex */
public final class VideoAutoPlayException extends HttpDataSource.HttpDataSourceException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoAutoPlayException(d dataSpec) {
        super(CloseCodes.NORMAL_CLOSURE);
        Intrinsics.checkNotNullParameter(dataSpec, "dataSpec");
    }
}
