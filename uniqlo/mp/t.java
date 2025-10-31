package mp;

import android.graphics.Color;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.os.Trace;
import android.util.Log;
import android.view.View;
import androidx.cardview.widget.CardView;
import com.google.zxing.WriterException;
import com.uniqlo.sg.catalogue.R;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GlobalInterceptors.java */
/* loaded from: classes2.dex */
public class t implements yq.j, dagger.android.a, yq.b, lh.m, mb.c, yq.f, yq.k {

    /* renamed from: x0, reason: collision with root package name */
    public static int f23587x0;

    /* renamed from: a, reason: collision with root package name */
    public static final int[] f23551a = {R.attr.activeFocusThumbAlpha, R.attr.activeFocusThumbColor, R.attr.activeLabelColor, R.attr.activeLineColor, R.attr.activeLineThickness, R.attr.activeThumbColor, R.attr.activeThumbFocusRadius, R.attr.activeThumbLabelColor, R.attr.activeThumbRadius, R.attr.activeTickColor, R.attr.activeTickRadius, R.attr.count, R.attr.end, R.attr.endFixed, R.attr.fixedLabelColor, R.attr.fixedLineColor, R.attr.fixedLineThickness, R.attr.fixedThumbColor, R.attr.fixedThumbLabelColor, R.attr.fixedThumbRadius, R.attr.fixedTickColor, R.attr.fixedTickRadius, R.attr.innerRangePadding, R.attr.innerRangePaddingLeft, R.attr.innerRangePaddingRight, R.attr.labelColor, R.attr.labelFontSize, R.attr.labelMarginBottom, R.attr.lineColor, R.attr.lineThickness, R.attr.maxDistance, R.attr.minDistance, R.attr.minDistanceBetweenLabels, R.attr.movable, R.attr.showActiveTicks, R.attr.showFixedLine, R.attr.showFixedTicks, R.attr.showLabels, R.attr.showTicks, R.attr.start, R.attr.startFixed, R.attr.thumbDrawable, R.attr.thumbSize, R.attr.tickColor, R.attr.tickHeight, R.attr.tickMode, R.attr.tickRadius, R.attr.tickWidth};

    /* renamed from: b, reason: collision with root package name */
    public static final int[] f23553b = {android.R.attr.orientation, android.R.attr.id, android.R.attr.visibility, android.R.attr.layout_width, android.R.attr.layout_height, android.R.attr.layout_marginLeft, android.R.attr.layout_marginTop, android.R.attr.layout_marginRight, android.R.attr.layout_marginBottom, android.R.attr.maxWidth, android.R.attr.maxHeight, android.R.attr.minWidth, android.R.attr.minHeight, android.R.attr.alpha, android.R.attr.transformPivotX, android.R.attr.transformPivotY, android.R.attr.translationX, android.R.attr.translationY, android.R.attr.scaleX, android.R.attr.scaleY, android.R.attr.rotation, android.R.attr.rotationX, android.R.attr.rotationY, android.R.attr.layout_marginStart, android.R.attr.layout_marginEnd, android.R.attr.translationZ, android.R.attr.elevation, R.attr.animateCircleAngleTo, R.attr.animateRelativeTo, R.attr.barrierAllowsGoneWidgets, R.attr.barrierDirection, R.attr.barrierMargin, R.attr.chainUseRtl, R.attr.constraint_referenced_ids, R.attr.constraint_referenced_tags, R.attr.drawPath, R.attr.flow_firstHorizontalBias, R.attr.flow_firstHorizontalStyle, R.attr.flow_firstVerticalBias, R.attr.flow_firstVerticalStyle, R.attr.flow_horizontalAlign, R.attr.flow_horizontalBias, R.attr.flow_horizontalGap, R.attr.flow_horizontalStyle, R.attr.flow_lastHorizontalBias, R.attr.flow_lastHorizontalStyle, R.attr.flow_lastVerticalBias, R.attr.flow_lastVerticalStyle, R.attr.flow_maxElementsWrap, R.attr.flow_verticalAlign, R.attr.flow_verticalBias, R.attr.flow_verticalGap, R.attr.flow_verticalStyle, R.attr.flow_wrapMode, R.attr.guidelineUseRtl, R.attr.layout_constrainedHeight, R.attr.layout_constrainedWidth, R.attr.layout_constraintBaseline_creator, R.attr.layout_constraintBaseline_toBaselineOf, R.attr.layout_constraintBaseline_toBottomOf, R.attr.layout_constraintBaseline_toTopOf, R.attr.layout_constraintBottom_creator, R.attr.layout_constraintBottom_toBottomOf, R.attr.layout_constraintBottom_toTopOf, R.attr.layout_constraintCircle, R.attr.layout_constraintCircleAngle, R.attr.layout_constraintCircleRadius, R.attr.layout_constraintDimensionRatio, R.attr.layout_constraintEnd_toEndOf, R.attr.layout_constraintEnd_toStartOf, R.attr.layout_constraintGuide_begin, R.attr.layout_constraintGuide_end, R.attr.layout_constraintGuide_percent, R.attr.layout_constraintHeight, R.attr.layout_constraintHeight_default, R.attr.layout_constraintHeight_max, R.attr.layout_constraintHeight_min, R.attr.layout_constraintHeight_percent, R.attr.layout_constraintHorizontal_bias, R.attr.layout_constraintHorizontal_chainStyle, R.attr.layout_constraintHorizontal_weight, R.attr.layout_constraintLeft_creator, R.attr.layout_constraintLeft_toLeftOf, R.attr.layout_constraintLeft_toRightOf, R.attr.layout_constraintRight_creator, R.attr.layout_constraintRight_toLeftOf, R.attr.layout_constraintRight_toRightOf, R.attr.layout_constraintStart_toEndOf, R.attr.layout_constraintStart_toStartOf, R.attr.layout_constraintTag, R.attr.layout_constraintTop_creator, R.attr.layout_constraintTop_toBottomOf, R.attr.layout_constraintTop_toTopOf, R.attr.layout_constraintVertical_bias, R.attr.layout_constraintVertical_chainStyle, R.attr.layout_constraintVertical_weight, R.attr.layout_constraintWidth, R.attr.layout_constraintWidth_default, R.attr.layout_constraintWidth_max, R.attr.layout_constraintWidth_min, R.attr.layout_constraintWidth_percent, R.attr.layout_editor_absoluteX, R.attr.layout_editor_absoluteY, R.attr.layout_goneMarginBaseline, R.attr.layout_goneMarginBottom, R.attr.layout_goneMarginEnd, R.attr.layout_goneMarginLeft, R.attr.layout_goneMarginRight, R.attr.layout_goneMarginStart, R.attr.layout_goneMarginTop, R.attr.layout_marginBaseline, R.attr.layout_wrapBehaviorInParent, R.attr.motionProgress, R.attr.motionStagger, R.attr.pathMotionArc, R.attr.pivotAnchor, R.attr.polarRelativeTo, R.attr.quantizeMotionInterpolator, R.attr.quantizeMotionPhase, R.attr.quantizeMotionSteps, R.attr.transformPivotTarget, R.attr.transitionEasing, R.attr.transitionPathRotate, R.attr.visibilityMode};

    /* renamed from: c, reason: collision with root package name */
    public static final int[] f23555c = {android.R.attr.orientation, android.R.attr.padding, android.R.attr.paddingLeft, android.R.attr.paddingTop, android.R.attr.paddingRight, android.R.attr.paddingBottom, android.R.attr.visibility, android.R.attr.layout_width, android.R.attr.layout_height, android.R.attr.layout_margin, android.R.attr.layout_marginLeft, android.R.attr.layout_marginTop, android.R.attr.layout_marginRight, android.R.attr.layout_marginBottom, android.R.attr.maxWidth, android.R.attr.maxHeight, android.R.attr.minWidth, android.R.attr.minHeight, android.R.attr.paddingStart, android.R.attr.paddingEnd, android.R.attr.layout_marginStart, android.R.attr.layout_marginEnd, android.R.attr.elevation, android.R.attr.layout_marginHorizontal, android.R.attr.layout_marginVertical, R.attr.barrierAllowsGoneWidgets, R.attr.barrierDirection, R.attr.barrierMargin, R.attr.chainUseRtl, R.attr.circularflow_angles, R.attr.circularflow_defaultAngle, R.attr.circularflow_defaultRadius, R.attr.circularflow_radiusInDP, R.attr.circularflow_viewCenter, R.attr.constraintSet, R.attr.constraint_referenced_ids, R.attr.constraint_referenced_tags, R.attr.flow_firstHorizontalBias, R.attr.flow_firstHorizontalStyle, R.attr.flow_firstVerticalBias, R.attr.flow_firstVerticalStyle, R.attr.flow_horizontalAlign, R.attr.flow_horizontalBias, R.attr.flow_horizontalGap, R.attr.flow_horizontalStyle, R.attr.flow_lastHorizontalBias, R.attr.flow_lastHorizontalStyle, R.attr.flow_lastVerticalBias, R.attr.flow_lastVerticalStyle, R.attr.flow_maxElementsWrap, R.attr.flow_verticalAlign, R.attr.flow_verticalBias, R.attr.flow_verticalGap, R.attr.flow_verticalStyle, R.attr.flow_wrapMode, R.attr.guidelineUseRtl, R.attr.layoutDescription, R.attr.layout_constrainedHeight, R.attr.layout_constrainedWidth, R.attr.layout_constraintBaseline_creator, R.attr.layout_constraintBaseline_toBaselineOf, R.attr.layout_constraintBaseline_toBottomOf, R.attr.layout_constraintBaseline_toTopOf, R.attr.layout_constraintBottom_creator, R.attr.layout_constraintBottom_toBottomOf, R.attr.layout_constraintBottom_toTopOf, R.attr.layout_constraintCircle, R.attr.layout_constraintCircleAngle, R.attr.layout_constraintCircleRadius, R.attr.layout_constraintDimensionRatio, R.attr.layout_constraintEnd_toEndOf, R.attr.layout_constraintEnd_toStartOf, R.attr.layout_constraintGuide_begin, R.attr.layout_constraintGuide_end, R.attr.layout_constraintGuide_percent, R.attr.layout_constraintHeight, R.attr.layout_constraintHeight_default, R.attr.layout_constraintHeight_max, R.attr.layout_constraintHeight_min, R.attr.layout_constraintHeight_percent, R.attr.layout_constraintHorizontal_bias, R.attr.layout_constraintHorizontal_chainStyle, R.attr.layout_constraintHorizontal_weight, R.attr.layout_constraintLeft_creator, R.attr.layout_constraintLeft_toLeftOf, R.attr.layout_constraintLeft_toRightOf, R.attr.layout_constraintRight_creator, R.attr.layout_constraintRight_toLeftOf, R.attr.layout_constraintRight_toRightOf, R.attr.layout_constraintStart_toEndOf, R.attr.layout_constraintStart_toStartOf, R.attr.layout_constraintTag, R.attr.layout_constraintTop_creator, R.attr.layout_constraintTop_toBottomOf, R.attr.layout_constraintTop_toTopOf, R.attr.layout_constraintVertical_bias, R.attr.layout_constraintVertical_chainStyle, R.attr.layout_constraintVertical_weight, R.attr.layout_constraintWidth, R.attr.layout_constraintWidth_default, R.attr.layout_constraintWidth_max, R.attr.layout_constraintWidth_min, R.attr.layout_constraintWidth_percent, R.attr.layout_editor_absoluteX, R.attr.layout_editor_absoluteY, R.attr.layout_goneMarginBaseline, R.attr.layout_goneMarginBottom, R.attr.layout_goneMarginEnd, R.attr.layout_goneMarginLeft, R.attr.layout_goneMarginRight, R.attr.layout_goneMarginStart, R.attr.layout_goneMarginTop, R.attr.layout_marginBaseline, R.attr.layout_optimizationLevel, R.attr.layout_wrapBehaviorInParent};

    /* renamed from: d, reason: collision with root package name */
    public static final int[] f23557d = {android.R.attr.orientation, android.R.attr.id, android.R.attr.visibility, android.R.attr.layout_width, android.R.attr.layout_height, android.R.attr.layout_marginLeft, android.R.attr.layout_marginTop, android.R.attr.layout_marginRight, android.R.attr.layout_marginBottom, android.R.attr.maxWidth, android.R.attr.maxHeight, android.R.attr.minWidth, android.R.attr.minHeight, android.R.attr.alpha, android.R.attr.transformPivotX, android.R.attr.transformPivotY, android.R.attr.translationX, android.R.attr.translationY, android.R.attr.scaleX, android.R.attr.scaleY, android.R.attr.rotation, android.R.attr.rotationX, android.R.attr.rotationY, android.R.attr.layout_marginStart, android.R.attr.layout_marginEnd, android.R.attr.translationZ, android.R.attr.elevation, R.attr.animateCircleAngleTo, R.attr.animateRelativeTo, R.attr.barrierAllowsGoneWidgets, R.attr.barrierDirection, R.attr.barrierMargin, R.attr.chainUseRtl, R.attr.constraint_referenced_ids, R.attr.drawPath, R.attr.flow_firstHorizontalBias, R.attr.flow_firstHorizontalStyle, R.attr.flow_firstVerticalBias, R.attr.flow_firstVerticalStyle, R.attr.flow_horizontalAlign, R.attr.flow_horizontalBias, R.attr.flow_horizontalGap, R.attr.flow_horizontalStyle, R.attr.flow_lastHorizontalBias, R.attr.flow_lastHorizontalStyle, R.attr.flow_lastVerticalBias, R.attr.flow_lastVerticalStyle, R.attr.flow_maxElementsWrap, R.attr.flow_verticalAlign, R.attr.flow_verticalBias, R.attr.flow_verticalGap, R.attr.flow_verticalStyle, R.attr.flow_wrapMode, R.attr.guidelineUseRtl, R.attr.layout_constrainedHeight, R.attr.layout_constrainedWidth, R.attr.layout_constraintBaseline_creator, R.attr.layout_constraintBottom_creator, R.attr.layout_constraintCircleAngle, R.attr.layout_constraintCircleRadius, R.attr.layout_constraintDimensionRatio, R.attr.layout_constraintGuide_begin, R.attr.layout_constraintGuide_end, R.attr.layout_constraintGuide_percent, R.attr.layout_constraintHeight, R.attr.layout_constraintHeight_default, R.attr.layout_constraintHeight_max, R.attr.layout_constraintHeight_min, R.attr.layout_constraintHeight_percent, R.attr.layout_constraintHorizontal_bias, R.attr.layout_constraintHorizontal_chainStyle, R.attr.layout_constraintHorizontal_weight, R.attr.layout_constraintLeft_creator, R.attr.layout_constraintRight_creator, R.attr.layout_constraintTag, R.attr.layout_constraintTop_creator, R.attr.layout_constraintVertical_bias, R.attr.layout_constraintVertical_chainStyle, R.attr.layout_constraintVertical_weight, R.attr.layout_constraintWidth, R.attr.layout_constraintWidth_default, R.attr.layout_constraintWidth_max, R.attr.layout_constraintWidth_min, R.attr.layout_constraintWidth_percent, R.attr.layout_editor_absoluteX, R.attr.layout_editor_absoluteY, R.attr.layout_goneMarginBaseline, R.attr.layout_goneMarginBottom, R.attr.layout_goneMarginEnd, R.attr.layout_goneMarginLeft, R.attr.layout_goneMarginRight, R.attr.layout_goneMarginStart, R.attr.layout_goneMarginTop, R.attr.layout_marginBaseline, R.attr.layout_wrapBehaviorInParent, R.attr.motionProgress, R.attr.motionStagger, R.attr.motionTarget, R.attr.pathMotionArc, R.attr.pivotAnchor, R.attr.polarRelativeTo, R.attr.quantizeMotionInterpolator, R.attr.quantizeMotionPhase, R.attr.quantizeMotionSteps, R.attr.transformPivotTarget, R.attr.transitionEasing, R.attr.transitionPathRotate, R.attr.visibilityMode};

    /* renamed from: e, reason: collision with root package name */
    public static final int[] f23559e = {android.R.attr.orientation, android.R.attr.id, android.R.attr.visibility, android.R.attr.layout_width, android.R.attr.layout_height, android.R.attr.layout_marginLeft, android.R.attr.layout_marginTop, android.R.attr.layout_marginRight, android.R.attr.layout_marginBottom, android.R.attr.maxWidth, android.R.attr.maxHeight, android.R.attr.minWidth, android.R.attr.minHeight, android.R.attr.pivotX, android.R.attr.pivotY, android.R.attr.alpha, android.R.attr.transformPivotX, android.R.attr.transformPivotY, android.R.attr.translationX, android.R.attr.translationY, android.R.attr.scaleX, android.R.attr.scaleY, android.R.attr.rotation, android.R.attr.rotationX, android.R.attr.rotationY, android.R.attr.layout_marginStart, android.R.attr.layout_marginEnd, android.R.attr.translationZ, android.R.attr.elevation, R.attr.animateCircleAngleTo, R.attr.animateRelativeTo, R.attr.barrierAllowsGoneWidgets, R.attr.barrierDirection, R.attr.barrierMargin, R.attr.chainUseRtl, R.attr.constraintRotate, R.attr.constraint_referenced_ids, R.attr.constraint_referenced_tags, R.attr.deriveConstraintsFrom, R.attr.drawPath, R.attr.flow_firstHorizontalBias, R.attr.flow_firstHorizontalStyle, R.attr.flow_firstVerticalBias, R.attr.flow_firstVerticalStyle, R.attr.flow_horizontalAlign, R.attr.flow_horizontalBias, R.attr.flow_horizontalGap, R.attr.flow_horizontalStyle, R.attr.flow_lastHorizontalBias, R.attr.flow_lastHorizontalStyle, R.attr.flow_lastVerticalBias, R.attr.flow_lastVerticalStyle, R.attr.flow_maxElementsWrap, R.attr.flow_verticalAlign, R.attr.flow_verticalBias, R.attr.flow_verticalGap, R.attr.flow_verticalStyle, R.attr.flow_wrapMode, R.attr.guidelineUseRtl, R.attr.layout_constrainedHeight, R.attr.layout_constrainedWidth, R.attr.layout_constraintBaseline_creator, R.attr.layout_constraintBaseline_toBaselineOf, R.attr.layout_constraintBaseline_toBottomOf, R.attr.layout_constraintBaseline_toTopOf, R.attr.layout_constraintBottom_creator, R.attr.layout_constraintBottom_toBottomOf, R.attr.layout_constraintBottom_toTopOf, R.attr.layout_constraintCircle, R.attr.layout_constraintCircleAngle, R.attr.layout_constraintCircleRadius, R.attr.layout_constraintDimensionRatio, R.attr.layout_constraintEnd_toEndOf, R.attr.layout_constraintEnd_toStartOf, R.attr.layout_constraintGuide_begin, R.attr.layout_constraintGuide_end, R.attr.layout_constraintGuide_percent, R.attr.layout_constraintHeight_default, R.attr.layout_constraintHeight_max, R.attr.layout_constraintHeight_min, R.attr.layout_constraintHeight_percent, R.attr.layout_constraintHorizontal_bias, R.attr.layout_constraintHorizontal_chainStyle, R.attr.layout_constraintHorizontal_weight, R.attr.layout_constraintLeft_creator, R.attr.layout_constraintLeft_toLeftOf, R.attr.layout_constraintLeft_toRightOf, R.attr.layout_constraintRight_creator, R.attr.layout_constraintRight_toLeftOf, R.attr.layout_constraintRight_toRightOf, R.attr.layout_constraintStart_toEndOf, R.attr.layout_constraintStart_toStartOf, R.attr.layout_constraintTag, R.attr.layout_constraintTop_creator, R.attr.layout_constraintTop_toBottomOf, R.attr.layout_constraintTop_toTopOf, R.attr.layout_constraintVertical_bias, R.attr.layout_constraintVertical_chainStyle, R.attr.layout_constraintVertical_weight, R.attr.layout_constraintWidth_default, R.attr.layout_constraintWidth_max, R.attr.layout_constraintWidth_min, R.attr.layout_constraintWidth_percent, R.attr.layout_editor_absoluteX, R.attr.layout_editor_absoluteY, R.attr.layout_goneMarginBaseline, R.attr.layout_goneMarginBottom, R.attr.layout_goneMarginEnd, R.attr.layout_goneMarginLeft, R.attr.layout_goneMarginRight, R.attr.layout_goneMarginStart, R.attr.layout_goneMarginTop, R.attr.layout_marginBaseline, R.attr.layout_wrapBehaviorInParent, R.attr.motionProgress, R.attr.motionStagger, R.attr.pathMotionArc, R.attr.pivotAnchor, R.attr.polarRelativeTo, R.attr.quantizeMotionSteps, R.attr.transitionEasing, R.attr.transitionPathRotate};

    /* renamed from: f, reason: collision with root package name */
    public static final int[] f23560f = {R.attr.attributeName, R.attr.customBoolean, R.attr.customColorDrawableValue, R.attr.customColorValue, R.attr.customDimension, R.attr.customFloatValue, R.attr.customIntegerValue, R.attr.customPixelDimension, R.attr.customReference, R.attr.customStringValue, R.attr.methodName};

    /* renamed from: i, reason: collision with root package name */
    public static final int[] f23563i = {android.R.attr.orientation, android.R.attr.layout_width, android.R.attr.layout_height, android.R.attr.layout_marginLeft, android.R.attr.layout_marginTop, android.R.attr.layout_marginRight, android.R.attr.layout_marginBottom, android.R.attr.layout_marginStart, android.R.attr.layout_marginEnd, R.attr.barrierAllowsGoneWidgets, R.attr.barrierDirection, R.attr.barrierMargin, R.attr.chainUseRtl, R.attr.constraint_referenced_ids, R.attr.constraint_referenced_tags, R.attr.guidelineUseRtl, R.attr.layout_constrainedHeight, R.attr.layout_constrainedWidth, R.attr.layout_constraintBaseline_creator, R.attr.layout_constraintBaseline_toBaselineOf, R.attr.layout_constraintBaseline_toBottomOf, R.attr.layout_constraintBaseline_toTopOf, R.attr.layout_constraintBottom_creator, R.attr.layout_constraintBottom_toBottomOf, R.attr.layout_constraintBottom_toTopOf, R.attr.layout_constraintCircle, R.attr.layout_constraintCircleAngle, R.attr.layout_constraintCircleRadius, R.attr.layout_constraintDimensionRatio, R.attr.layout_constraintEnd_toEndOf, R.attr.layout_constraintEnd_toStartOf, R.attr.layout_constraintGuide_begin, R.attr.layout_constraintGuide_end, R.attr.layout_constraintGuide_percent, R.attr.layout_constraintHeight, R.attr.layout_constraintHeight_default, R.attr.layout_constraintHeight_max, R.attr.layout_constraintHeight_min, R.attr.layout_constraintHeight_percent, R.attr.layout_constraintHorizontal_bias, R.attr.layout_constraintHorizontal_chainStyle, R.attr.layout_constraintHorizontal_weight, R.attr.layout_constraintLeft_creator, R.attr.layout_constraintLeft_toLeftOf, R.attr.layout_constraintLeft_toRightOf, R.attr.layout_constraintRight_creator, R.attr.layout_constraintRight_toLeftOf, R.attr.layout_constraintRight_toRightOf, R.attr.layout_constraintStart_toEndOf, R.attr.layout_constraintStart_toStartOf, R.attr.layout_constraintTop_creator, R.attr.layout_constraintTop_toBottomOf, R.attr.layout_constraintTop_toTopOf, R.attr.layout_constraintVertical_bias, R.attr.layout_constraintVertical_chainStyle, R.attr.layout_constraintVertical_weight, R.attr.layout_constraintWidth, R.attr.layout_constraintWidth_default, R.attr.layout_constraintWidth_max, R.attr.layout_constraintWidth_min, R.attr.layout_constraintWidth_percent, R.attr.layout_editor_absoluteX, R.attr.layout_editor_absoluteY, R.attr.layout_goneMarginBaseline, R.attr.layout_goneMarginBottom, R.attr.layout_goneMarginEnd, R.attr.layout_goneMarginLeft, R.attr.layout_goneMarginRight, R.attr.layout_goneMarginStart, R.attr.layout_goneMarginTop, R.attr.layout_marginBaseline, R.attr.layout_wrapBehaviorInParent, R.attr.maxHeight, R.attr.maxWidth, R.attr.minHeight, R.attr.minWidth};

    /* renamed from: p, reason: collision with root package name */
    public static final int[] f23571p = {R.attr.animateCircleAngleTo, R.attr.animateRelativeTo, R.attr.drawPath, R.attr.motionPathRotate, R.attr.motionStagger, R.attr.pathMotionArc, R.attr.quantizeMotionInterpolator, R.attr.quantizeMotionPhase, R.attr.quantizeMotionSteps, R.attr.transitionEasing};

    /* renamed from: q, reason: collision with root package name */
    public static final int[] f23573q = {R.attr.onHide, R.attr.onShow};

    /* renamed from: r, reason: collision with root package name */
    public static final int[] f23575r = {android.R.attr.visibility, android.R.attr.alpha, R.attr.layout_constraintTag, R.attr.motionProgress, R.attr.visibilityMode};

    /* renamed from: s, reason: collision with root package name */
    public static final int[] f23577s = {android.R.attr.id, R.attr.constraints};

    /* renamed from: t, reason: collision with root package name */
    public static final int[] f23579t = {android.R.attr.transformPivotX, android.R.attr.transformPivotY, android.R.attr.translationX, android.R.attr.translationY, android.R.attr.scaleX, android.R.attr.scaleY, android.R.attr.rotation, android.R.attr.rotationX, android.R.attr.rotationY, android.R.attr.translationZ, android.R.attr.elevation, R.attr.transformPivotTarget};
    public static final int[] u = {R.attr.constraints, R.attr.region_heightLessThan, R.attr.region_heightMoreThan, R.attr.region_widthLessThan, R.attr.region_widthMoreThan};

    /* renamed from: v, reason: collision with root package name */
    public static final t f23582v = new t();

    /* renamed from: w, reason: collision with root package name */
    public static final int[] f23584w = {R.attr.resize_mode};

    /* renamed from: x, reason: collision with root package name */
    public static final int[] f23586x = {R.attr.ad_marker_color, R.attr.ad_marker_width, R.attr.bar_gravity, R.attr.bar_height, R.attr.buffered_color, R.attr.played_ad_marker_color, R.attr.played_color, R.attr.scrubber_color, R.attr.scrubber_disabled_size, R.attr.scrubber_dragged_size, R.attr.scrubber_drawable, R.attr.scrubber_enabled_size, R.attr.touch_target_height, R.attr.unplayed_color};

    /* renamed from: y, reason: collision with root package name */
    public static final int[] f23588y = {R.attr.ad_marker_color, R.attr.ad_marker_width, R.attr.animation_enabled, R.attr.bar_gravity, R.attr.bar_height, R.attr.buffered_color, R.attr.controller_layout_id, R.attr.played_ad_marker_color, R.attr.played_color, R.attr.repeat_toggle_modes, R.attr.scrubber_color, R.attr.scrubber_disabled_size, R.attr.scrubber_dragged_size, R.attr.scrubber_drawable, R.attr.scrubber_enabled_size, R.attr.show_fastforward_button, R.attr.show_next_button, R.attr.show_previous_button, R.attr.show_rewind_button, R.attr.show_shuffle_button, R.attr.show_subtitle_button, R.attr.show_timeout, R.attr.show_vr_button, R.attr.time_bar_min_update_interval, R.attr.touch_target_height, R.attr.unplayed_color};

    /* renamed from: z, reason: collision with root package name */
    public static final int[] f23590z = {R.attr.ad_marker_color, R.attr.ad_marker_width, R.attr.animation_enabled, R.attr.auto_show, R.attr.bar_gravity, R.attr.bar_height, R.attr.buffered_color, R.attr.controller_layout_id, R.attr.default_artwork, R.attr.hide_during_ads, R.attr.hide_on_touch, R.attr.keep_content_on_player_reset, R.attr.played_ad_marker_color, R.attr.played_color, R.attr.player_layout_id, R.attr.repeat_toggle_modes, R.attr.resize_mode, R.attr.scrubber_color, R.attr.scrubber_disabled_size, R.attr.scrubber_dragged_size, R.attr.scrubber_drawable, R.attr.scrubber_enabled_size, R.attr.show_buffering, R.attr.show_shuffle_button, R.attr.show_subtitle_button, R.attr.show_timeout, R.attr.show_vr_button, R.attr.shutter_background_color, R.attr.surface_type, R.attr.time_bar_min_update_interval, R.attr.touch_target_height, R.attr.unplayed_color, R.attr.use_artwork, R.attr.use_controller};
    public static final int[] A = {R.attr.background, R.attr.backgroundSplit, R.attr.backgroundStacked, R.attr.contentInsetEnd, R.attr.contentInsetEndWithActions, R.attr.contentInsetLeft, R.attr.contentInsetRight, R.attr.contentInsetStart, R.attr.contentInsetStartWithNavigation, R.attr.customNavigationLayout, R.attr.displayOptions, R.attr.divider, R.attr.elevation, R.attr.height, R.attr.hideOnContentScroll, R.attr.homeAsUpIndicator, R.attr.homeLayout, R.attr.icon, R.attr.indeterminateProgressStyle, R.attr.itemPadding, R.attr.logo, R.attr.navigationMode, R.attr.popupTheme, R.attr.progressBarPadding, R.attr.progressBarStyle, R.attr.subtitle, R.attr.subtitleTextStyle, R.attr.title, R.attr.titleTextStyle};
    public static final int[] B = {android.R.attr.layout_gravity};
    public static final int[] C = {android.R.attr.minWidth};
    public static final int[] D = {R.attr.background, R.attr.backgroundSplit, R.attr.closeItemLayout, R.attr.height, R.attr.subtitleTextStyle, R.attr.titleTextStyle};
    public static final int[] E = {android.R.attr.layout, R.attr.buttonIconDimen, R.attr.buttonPanelSideLayout, R.attr.listItemLayout, R.attr.listLayout, R.attr.multiChoiceItemLayout, R.attr.showTitle, R.attr.singleChoiceItemLayout};
    public static final int[] F = {android.R.attr.src, R.attr.srcCompat, R.attr.tint, R.attr.tintMode};
    public static final int[] G = {android.R.attr.thumb, R.attr.tickMark, R.attr.tickMarkTint, R.attr.tickMarkTintMode};
    public static final int[] H = {android.R.attr.textAppearance, android.R.attr.drawableTop, android.R.attr.drawableBottom, android.R.attr.drawableLeft, android.R.attr.drawableRight, android.R.attr.drawableStart, android.R.attr.drawableEnd};
    public static final int[] I = {android.R.attr.textAppearance, R.attr.autoSizeMaxTextSize, R.attr.autoSizeMinTextSize, R.attr.autoSizePresetSizes, R.attr.autoSizeStepGranularity, R.attr.autoSizeTextType, R.attr.drawableBottomCompat, R.attr.drawableEndCompat, R.attr.drawableLeftCompat, R.attr.drawableRightCompat, R.attr.drawableStartCompat, R.attr.drawableTint, R.attr.drawableTintMode, R.attr.drawableTopCompat, R.attr.emojiCompatEnabled, R.attr.firstBaselineToTopHeight, R.attr.fontFamily, R.attr.fontVariationSettings, R.attr.lastBaselineToBottomHeight, R.attr.lineHeight, R.attr.textAllCaps, R.attr.textLocale};
    public static final int[] J = {android.R.attr.windowIsFloating, android.R.attr.windowAnimationStyle, R.attr.actionBarDivider, R.attr.actionBarItemBackground, R.attr.actionBarPopupTheme, R.attr.actionBarSize, R.attr.actionBarSplitStyle, R.attr.actionBarStyle, R.attr.actionBarTabBarStyle, R.attr.actionBarTabStyle, R.attr.actionBarTabTextStyle, R.attr.actionBarTheme, R.attr.actionBarWidgetTheme, R.attr.actionButtonStyle, R.attr.actionDropDownStyle, R.attr.actionMenuTextAppearance, R.attr.actionMenuTextColor, R.attr.actionModeBackground, R.attr.actionModeCloseButtonStyle, R.attr.actionModeCloseContentDescription, R.attr.actionModeCloseDrawable, R.attr.actionModeCopyDrawable, R.attr.actionModeCutDrawable, R.attr.actionModeFindDrawable, R.attr.actionModePasteDrawable, R.attr.actionModePopupWindowStyle, R.attr.actionModeSelectAllDrawable, R.attr.actionModeShareDrawable, R.attr.actionModeSplitBackground, R.attr.actionModeStyle, R.attr.actionModeTheme, R.attr.actionModeWebSearchDrawable, R.attr.actionOverflowButtonStyle, R.attr.actionOverflowMenuStyle, R.attr.activityChooserViewStyle, R.attr.alertDialogButtonGroupStyle, R.attr.alertDialogCenterButtons, R.attr.alertDialogStyle, R.attr.alertDialogTheme, R.attr.autoCompleteTextViewStyle, R.attr.borderlessButtonStyle, R.attr.buttonBarButtonStyle, R.attr.buttonBarNegativeButtonStyle, R.attr.buttonBarNeutralButtonStyle, R.attr.buttonBarPositiveButtonStyle, R.attr.buttonBarStyle, R.attr.buttonStyle, R.attr.buttonStyleSmall, R.attr.checkboxStyle, R.attr.checkedTextViewStyle, R.attr.colorAccent, R.attr.colorBackgroundFloating, R.attr.colorButtonNormal, R.attr.colorControlActivated, R.attr.colorControlHighlight, R.attr.colorControlNormal, R.attr.colorError, R.attr.colorPrimary, R.attr.colorPrimaryDark, R.attr.colorSwitchThumbNormal, R.attr.controlBackground, R.attr.dialogCornerRadius, R.attr.dialogPreferredPadding, R.attr.dialogTheme, R.attr.dividerHorizontal, R.attr.dividerVertical, R.attr.dropDownListViewStyle, R.attr.dropdownListPreferredItemHeight, R.attr.editTextBackground, R.attr.editTextColor, R.attr.editTextStyle, R.attr.homeAsUpIndicator, R.attr.imageButtonStyle, R.attr.listChoiceBackgroundIndicator, R.attr.listChoiceIndicatorMultipleAnimated, R.attr.listChoiceIndicatorSingleAnimated, R.attr.listDividerAlertDialog, R.attr.listMenuViewStyle, R.attr.listPopupWindowStyle, R.attr.listPreferredItemHeight, R.attr.listPreferredItemHeightLarge, R.attr.listPreferredItemHeightSmall, R.attr.listPreferredItemPaddingEnd, R.attr.listPreferredItemPaddingLeft, R.attr.listPreferredItemPaddingRight, R.attr.listPreferredItemPaddingStart, R.attr.panelBackground, R.attr.panelMenuListTheme, R.attr.panelMenuListWidth, R.attr.popupMenuStyle, R.attr.popupWindowStyle, R.attr.radioButtonStyle, R.attr.ratingBarStyle, R.attr.ratingBarStyleIndicator, R.attr.ratingBarStyleSmall, R.attr.searchViewStyle, R.attr.seekBarStyle, R.attr.selectableItemBackground, R.attr.selectableItemBackgroundBorderless, R.attr.spinnerDropDownItemStyle, R.attr.spinnerStyle, R.attr.switchStyle, R.attr.textAppearanceLargePopupMenu, R.attr.textAppearanceListItem, R.attr.textAppearanceListItemSecondary, R.attr.textAppearanceListItemSmall, R.attr.textAppearancePopupMenuHeader, R.attr.textAppearanceSearchResultSubtitle, R.attr.textAppearanceSearchResultTitle, R.attr.textAppearanceSmallPopupMenu, R.attr.textColorAlertDialogListItem, R.attr.textColorSearchUrl, R.attr.toolbarNavigationButtonStyle, R.attr.toolbarStyle, R.attr.tooltipForegroundColor, R.attr.tooltipFrameBackground, R.attr.viewInflaterClass, R.attr.windowActionBar, R.attr.windowActionBarOverlay, R.attr.windowActionModeOverlay, R.attr.windowFixedHeightMajor, R.attr.windowFixedHeightMinor, R.attr.windowFixedWidthMajor, R.attr.windowFixedWidthMinor, R.attr.windowMinWidthMajor, R.attr.windowMinWidthMinor, R.attr.windowNoTitle};
    public static final int[] K = {R.attr.allowStacking};
    public static final int[] L = {android.R.attr.checkMark, R.attr.checkMarkCompat, R.attr.checkMarkTint, R.attr.checkMarkTintMode};
    public static final int[] M = {android.R.attr.button, R.attr.buttonCompat, R.attr.buttonTint, R.attr.buttonTintMode};
    public static final int[] N = {android.R.attr.gravity, android.R.attr.orientation, android.R.attr.baselineAligned, android.R.attr.baselineAlignedChildIndex, android.R.attr.weightSum, R.attr.divider, R.attr.dividerPadding, R.attr.measureWithLargestChild, R.attr.showDividers};
    public static final int[] O = {android.R.attr.dropDownHorizontalOffset, android.R.attr.dropDownVerticalOffset};
    public static final int[] P = {android.R.attr.enabled, android.R.attr.id, android.R.attr.visible, android.R.attr.menuCategory, android.R.attr.orderInCategory, android.R.attr.checkableBehavior};
    public static final int[] Q = {android.R.attr.icon, android.R.attr.enabled, android.R.attr.id, android.R.attr.checked, android.R.attr.visible, android.R.attr.menuCategory, android.R.attr.orderInCategory, android.R.attr.title, android.R.attr.titleCondensed, android.R.attr.alphabeticShortcut, android.R.attr.numericShortcut, android.R.attr.checkable, android.R.attr.onClick, R.attr.actionLayout, R.attr.actionProviderClass, R.attr.actionViewClass, R.attr.alphabeticModifiers, R.attr.contentDescription, R.attr.iconTint, R.attr.iconTintMode, R.attr.numericModifiers, R.attr.showAsAction, R.attr.tooltipText};
    public static final int[] R = {android.R.attr.windowAnimationStyle, android.R.attr.itemTextAppearance, android.R.attr.horizontalDivider, android.R.attr.verticalDivider, android.R.attr.headerBackground, android.R.attr.itemBackground, android.R.attr.itemIconDisabledAlpha, R.attr.preserveIconSpacing, R.attr.subMenuArrow};
    public static final int[] S = {android.R.attr.popupBackground, android.R.attr.popupAnimationStyle, R.attr.overlapAnchor};
    public static final int[] T = {R.attr.paddingBottomNoButtons, R.attr.paddingTopNoTitle};
    public static final int[] U = {android.R.attr.textAppearance, android.R.attr.focusable, android.R.attr.maxWidth, android.R.attr.text, android.R.attr.hint, android.R.attr.inputType, android.R.attr.imeOptions, R.attr.animateMenuItems, R.attr.animateNavigationIcon, R.attr.autoShowKeyboard, R.attr.backHandlingEnabled, R.attr.backgroundTint, R.attr.closeIcon, R.attr.commitIcon, R.attr.defaultQueryHint, R.attr.goIcon, R.attr.headerLayout, R.attr.hideNavigationIcon, R.attr.iconifiedByDefault, R.attr.layout, R.attr.queryBackground, R.attr.queryHint, R.attr.searchHintIcon, R.attr.searchIcon, R.attr.searchPrefixText, R.attr.submitBackground, R.attr.suggestionRowLayout, R.attr.useDrawerArrowDrawable, R.attr.voiceIcon};
    public static final int[] V = {android.R.attr.entries, android.R.attr.popupBackground, android.R.attr.prompt, android.R.attr.dropDownWidth, R.attr.popupTheme};
    public static final int[] W = {android.R.attr.textOn, android.R.attr.textOff, android.R.attr.thumb, R.attr.showText, R.attr.splitTrack, R.attr.switchMinWidth, R.attr.switchPadding, R.attr.switchTextAppearance, R.attr.thumbTextPadding, R.attr.thumbTint, R.attr.thumbTintMode, R.attr.track, R.attr.trackTint, R.attr.trackTintMode};
    public static final int[] X = {android.R.attr.textSize, android.R.attr.typeface, android.R.attr.textStyle, android.R.attr.textColor, android.R.attr.textColorHint, android.R.attr.textColorLink, android.R.attr.shadowColor, android.R.attr.shadowDx, android.R.attr.shadowDy, android.R.attr.shadowRadius, android.R.attr.fontFamily, android.R.attr.textFontWeight, R.attr.fontFamily, R.attr.fontVariationSettings, R.attr.textAllCaps, R.attr.textLocale};
    public static final int[] Y = {android.R.attr.gravity, android.R.attr.minHeight, R.attr.buttonGravity, R.attr.collapseContentDescription, R.attr.collapseIcon, R.attr.contentInsetEnd, R.attr.contentInsetEndWithActions, R.attr.contentInsetLeft, R.attr.contentInsetRight, R.attr.contentInsetStart, R.attr.contentInsetStartWithNavigation, R.attr.logo, R.attr.logoDescription, R.attr.maxButtonHeight, R.attr.menu, R.attr.navigationContentDescription, R.attr.navigationIcon, R.attr.popupTheme, R.attr.subtitle, R.attr.subtitleTextAppearance, R.attr.subtitleTextColor, R.attr.title, R.attr.titleMargin, R.attr.titleMarginBottom, R.attr.titleMarginEnd, R.attr.titleMarginStart, R.attr.titleMarginTop, R.attr.titleMargins, R.attr.titleTextAppearance, R.attr.titleTextColor};
    public static final int[] Z = {android.R.attr.theme, android.R.attr.focusable, R.attr.paddingEnd, R.attr.paddingStart, R.attr.theme};

    /* renamed from: a0, reason: collision with root package name */
    public static final int[] f23552a0 = {android.R.attr.background, R.attr.backgroundTint, R.attr.backgroundTintMode};

    /* renamed from: b0, reason: collision with root package name */
    public static final int[] f23554b0 = {android.R.attr.id, android.R.attr.layout, android.R.attr.inflatedId};

    /* renamed from: c0, reason: collision with root package name */
    public static final int[] f23556c0 = {R.attr.shimmer_auto_start, R.attr.shimmer_base_alpha, R.attr.shimmer_base_color, R.attr.shimmer_clip_to_children, R.attr.shimmer_colored, R.attr.shimmer_direction, R.attr.shimmer_dropoff, R.attr.shimmer_duration, R.attr.shimmer_fixed_height, R.attr.shimmer_fixed_width, R.attr.shimmer_height_ratio, R.attr.shimmer_highlight_alpha, R.attr.shimmer_highlight_color, R.attr.shimmer_intensity, R.attr.shimmer_repeat_count, R.attr.shimmer_repeat_delay, R.attr.shimmer_repeat_mode, R.attr.shimmer_shape, R.attr.shimmer_tilt, R.attr.shimmer_width_ratio};

    /* renamed from: d0, reason: collision with root package name */
    public static final t f23558d0 = new t();
    public static final float[][] e0 = {new float[]{0.401288f, 0.650173f, -0.051461f}, new float[]{-0.250268f, 1.204414f, 0.045854f}, new float[]{-0.002079f, 0.048952f, 0.953127f}};

    /* renamed from: f0, reason: collision with root package name */
    public static final float[][] f23561f0 = {new float[]{1.8620678f, -1.0112547f, 0.14918678f}, new float[]{0.38752654f, 0.62144744f, -0.00897398f}, new float[]{-0.0158415f, -0.03412294f, 1.0499644f}};
    public static final float[] g0 = {95.047f, 100.0f, 108.883f};

    /* renamed from: h0, reason: collision with root package name */
    public static final float[][] f23562h0 = {new float[]{0.41233894f, 0.35762063f, 0.18051042f}, new float[]{0.2126f, 0.7152f, 0.0722f}, new float[]{0.01932141f, 0.11916382f, 0.9503448f}};

    /* renamed from: i0, reason: collision with root package name */
    public static final t f23564i0 = new t();

    /* renamed from: j0, reason: collision with root package name */
    public static final int[] f23565j0 = {0, 4, 1, 5};

    /* renamed from: k0, reason: collision with root package name */
    public static final int[] f23566k0 = {6, 2, 7, 3};

    /* renamed from: l0, reason: collision with root package name */
    public static final int[] f23567l0 = {8, 1, 1, 1, 1, 1, 1, 3};

    /* renamed from: m0, reason: collision with root package name */
    public static final int[] f23568m0 = {7, 1, 1, 3, 1, 1, 1, 2, 1};

    /* renamed from: n0, reason: collision with root package name */
    public static final t f23569n0 = new t();

    /* renamed from: o0, reason: collision with root package name */
    public static final t f23570o0 = new t();

    /* renamed from: p0, reason: collision with root package name */
    public static final int[] f23572p0 = {android.R.attr.name, android.R.attr.id, android.R.attr.tag};

    /* renamed from: q0, reason: collision with root package name */
    public static final int[] f23574q0 = {android.R.attr.name, android.R.attr.tag};

    /* renamed from: r0, reason: collision with root package name */
    public static final int[] f23576r0 = {1769172845, 1769172786, 1769172787, 1769172788, 1769172789, 1769172790, 1769172793, 1635148593, 1752589105, 1751479857, 1635135537, 1836069937, 1836069938, 862401121, 862401122, 862417462, 862417718, 862414134, 862414646, 1295275552, 1295270176, 1714714144, 1801741417, 1295275600, 1903435808, 1297305174, 1684175153, 1769172332, 1885955686};

    /* renamed from: s0, reason: collision with root package name */
    public static final int[] f23578s0 = {R.attr.maxHeightPct, R.attr.maxWidthPct};

    /* renamed from: t0, reason: collision with root package name */
    public static final int[][] f23580t0 = {new int[]{1, 1, 1, 1, 1, 1, 1}, new int[]{1, 0, 0, 0, 0, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 0, 0, 0, 0, 1}, new int[]{1, 1, 1, 1, 1, 1, 1}};

    /* renamed from: u0, reason: collision with root package name */
    public static final int[][] f23581u0 = {new int[]{1, 1, 1, 1, 1}, new int[]{1, 0, 0, 0, 1}, new int[]{1, 0, 1, 0, 1}, new int[]{1, 0, 0, 0, 1}, new int[]{1, 1, 1, 1, 1}};

    /* renamed from: v0, reason: collision with root package name */
    public static final int[][] f23583v0 = {new int[]{-1, -1, -1, -1, -1, -1, -1}, new int[]{6, 18, -1, -1, -1, -1, -1}, new int[]{6, 22, -1, -1, -1, -1, -1}, new int[]{6, 26, -1, -1, -1, -1, -1}, new int[]{6, 30, -1, -1, -1, -1, -1}, new int[]{6, 34, -1, -1, -1, -1, -1}, new int[]{6, 22, 38, -1, -1, -1, -1}, new int[]{6, 24, 42, -1, -1, -1, -1}, new int[]{6, 26, 46, -1, -1, -1, -1}, new int[]{6, 28, 50, -1, -1, -1, -1}, new int[]{6, 30, 54, -1, -1, -1, -1}, new int[]{6, 32, 58, -1, -1, -1, -1}, new int[]{6, 34, 62, -1, -1, -1, -1}, new int[]{6, 26, 46, 66, -1, -1, -1}, new int[]{6, 26, 48, 70, -1, -1, -1}, new int[]{6, 26, 50, 74, -1, -1, -1}, new int[]{6, 30, 54, 78, -1, -1, -1}, new int[]{6, 30, 56, 82, -1, -1, -1}, new int[]{6, 30, 58, 86, -1, -1, -1}, new int[]{6, 34, 62, 90, -1, -1, -1}, new int[]{6, 28, 50, 72, 94, -1, -1}, new int[]{6, 26, 50, 74, 98, -1, -1}, new int[]{6, 30, 54, 78, 102, -1, -1}, new int[]{6, 28, 54, 80, 106, -1, -1}, new int[]{6, 32, 58, 84, 110, -1, -1}, new int[]{6, 30, 58, 86, 114, -1, -1}, new int[]{6, 34, 62, 90, 118, -1, -1}, new int[]{6, 26, 50, 74, 98, 122, -1}, new int[]{6, 30, 54, 78, 102, 126, -1}, new int[]{6, 26, 52, 78, 104, 130, -1}, new int[]{6, 30, 56, 82, 108, 134, -1}, new int[]{6, 34, 60, 86, 112, 138, -1}, new int[]{6, 30, 58, 86, 114, 142, -1}, new int[]{6, 34, 62, 90, 118, 146, -1}, new int[]{6, 30, 54, 78, 102, 126, 150}, new int[]{6, 24, 50, 76, 102, 128, 154}, new int[]{6, 28, 54, 80, 106, 132, 158}, new int[]{6, 32, 58, 84, 110, 136, 162}, new int[]{6, 26, 54, 82, 110, 138, 166}, new int[]{6, 30, 58, 86, 114, 142, 170}};

    /* renamed from: w0, reason: collision with root package name */
    public static final int[][] f23585w0 = {new int[]{8, 0}, new int[]{8, 1}, new int[]{8, 2}, new int[]{8, 3}, new int[]{8, 4}, new int[]{8, 5}, new int[]{8, 7}, new int[]{8, 8}, new int[]{7, 8}, new int[]{5, 8}, new int[]{4, 8}, new int[]{3, 8}, new int[]{2, 8}, new int[]{1, 8}, new int[]{0, 8}};

    /* renamed from: y0, reason: collision with root package name */
    public static final String[] f23589y0 = {"ad_activeview", "ad_click", "ad_exposure", "ad_query", "ad_reward", "adunit_exposure", "app_clear_data", "app_exception", "app_remove", "app_store_refund", "app_store_subscription_cancel", "app_store_subscription_convert", "app_store_subscription_renew", "app_upgrade", "app_update", "ga_campaign", "error", "first_open", "first_visit", "in_app_purchase", "notification_dismiss", "notification_foreground", "notification_open", "notification_receive", "os_update", "session_start", "session_start_with_rollout", "user_engagement", "ad_impression", "screen_view", "ga_extra_parameter", "app_background", "firebase_campaign"};

    /* renamed from: z0, reason: collision with root package name */
    public static final String[] f23591z0 = {"ad_impression"};
    public static final String[] A0 = {"_aa", "_ac", "_xa", "_aq", "_ar", "_xu", "_cd", "_ae", "_ui", "app_store_refund", "app_store_subscription_cancel", "app_store_subscription_convert", "app_store_subscription_renew", "_ug", "_au", "_cmp", "_err", "_f", "_v", "_iap", "_nd", "_nf", "_no", "_nr", "_ou", "_s", "_ssr", "_e", "_ai", "_vs", "_ep", "_ab", "_cmp"};
    public static final String[] B0 = {"purchase", "refund", "add_payment_info", "add_shipping_info", "add_to_cart", "add_to_wishlist", "begin_checkout", "remove_from_cart", "select_item", "select_promotion", "view_cart", "view_item", "view_item_list", "view_promotion", "ecommerce_purchase", "purchase_refund", "set_checkout_option", "checkout_progress", "select_content", "view_search_results"};
    public static final int[] C0 = {R.attr.stl_clickable, R.attr.stl_customTabTextLayoutId, R.attr.stl_customTabTextViewId, R.attr.stl_defaultTabBackground, R.attr.stl_defaultTabTextAllCaps, R.attr.stl_defaultTabTextColor, R.attr.stl_defaultTabTextHorizontalPadding, R.attr.stl_defaultTabTextMinWidth, R.attr.stl_defaultTabTextSize, R.attr.stl_distributeEvenly, R.attr.stl_dividerColor, R.attr.stl_dividerColors, R.attr.stl_dividerThickness, R.attr.stl_drawDecorationAfterTab, R.attr.stl_indicatorAlwaysInCenter, R.attr.stl_indicatorColor, R.attr.stl_indicatorColors, R.attr.stl_indicatorCornerRadius, R.attr.stl_indicatorGravity, R.attr.stl_indicatorInFront, R.attr.stl_indicatorInterpolation, R.attr.stl_indicatorThickness, R.attr.stl_indicatorWidth, R.attr.stl_indicatorWithoutPadding, R.attr.stl_overlineColor, R.attr.stl_overlineThickness, R.attr.stl_titleOffset, R.attr.stl_underlineColor, R.attr.stl_underlineThickness};

    public static void A(String str, float f10) {
        x(str + ": " + f10);
    }

    public static void B(String str, float f10, float f11) {
        x(str + ": (" + f10 + ", " + f11 + ")");
    }

    public static void C(String str) {
        Log.e("FIAM.Display", str);
    }

    public static void D(String str) {
        if (Log.isLoggable("FIAM.Display", 4)) {
            Log.i("FIAM.Display", str);
        }
    }

    public static void E(String str) {
        if (Log.isLoggable("FIAM.Headless", 4)) {
            Log.i("FIAM.Headless", str);
        }
    }

    public static void F(String str) {
        Log.w("FIAM.Headless", str);
    }

    public static float G(int[] iArr, int[] iArr2) {
        float f10;
        int length = iArr.length;
        int i10 = 0;
        int i11 = 0;
        for (int i12 = 0; i12 < length; i12++) {
            i10 += iArr[i12];
            i11 += iArr2[i12];
        }
        if (i10 < i11) {
            return Float.POSITIVE_INFINITY;
        }
        float f11 = i10;
        float f12 = f11 / i11;
        float f13 = 0.8f * f12;
        float f14 = 0.0f;
        for (int i13 = 0; i13 < length; i13++) {
            float f15 = iArr2[i13] * f12;
            float f16 = iArr[i13];
            if (f16 > f15) {
                f10 = f16 - f15;
            } else {
                f10 = f15 - f16;
            }
            if (f10 > f13) {
                return Float.POSITIVE_INFINITY;
            }
            f14 += f10;
        }
        return f14 / f11;
    }

    public static a4.f H(a4.f fVar, String[] strArr, Map map) {
        int i10 = 0;
        if (fVar == null) {
            if (strArr == null) {
                return null;
            }
            if (strArr.length == 1) {
                return (a4.f) map.get(strArr[0]);
            }
            if (strArr.length > 1) {
                a4.f fVar2 = new a4.f();
                int length = strArr.length;
                while (i10 < length) {
                    fVar2.a((a4.f) map.get(strArr[i10]));
                    i10++;
                }
                return fVar2;
            }
        } else {
            if (strArr != null && strArr.length == 1) {
                fVar.a((a4.f) map.get(strArr[0]));
                return fVar;
            }
            if (strArr != null && strArr.length > 1) {
                int length2 = strArr.length;
                while (i10 < length2) {
                    fVar.a((a4.f) map.get(strArr[i10]));
                    i10++;
                }
            }
        }
        return fVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ed A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00ef A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v2, types: [boolean, int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean J(b3.o oVar, boolean z10, boolean z11) {
        boolean z12;
        boolean z13;
        boolean z14;
        long j10;
        int i10;
        boolean z15;
        boolean z16;
        long length = oVar.getLength();
        long j11 = -1;
        long j12 = 4096;
        if (length != -1 && length <= 4096) {
            j12 = length;
        }
        int i11 = (int) j12;
        d2.q qVar = new d2.q(64);
        ?? r82 = 0;
        int i12 = 0;
        boolean z17 = false;
        while (i12 < i11) {
            qVar.D(8);
            if (!oVar.d(qVar.f11343a, r82, 8, true)) {
                break;
            }
            long w10 = qVar.w();
            int f10 = qVar.f();
            if (w10 == 1) {
                oVar.l(qVar.f11343a, 8, 8);
                i10 = 16;
                qVar.F(16);
                j10 = qVar.o();
            } else {
                if (w10 == 0) {
                    long length2 = oVar.getLength();
                    if (length2 != j11) {
                        w10 = (length2 - oVar.e()) + 8;
                    }
                }
                j10 = w10;
                i10 = 8;
            }
            long j13 = i10;
            if (j10 < j13) {
                return r82;
            }
            i12 += i10;
            if (f10 == 1836019574) {
                i11 += (int) j10;
                if (length != -1 && i11 > length) {
                    i11 = (int) length;
                }
                z15 = r82;
            } else if (f10 != 1836019558 && f10 != 1836475768) {
                if ((i12 + j10) - j13 >= i11) {
                    z12 = false;
                    z13 = true;
                    break;
                }
                int i13 = (int) (j10 - j13);
                i12 += i13;
                if (f10 == 1718909296) {
                    if (i13 < 8) {
                        return false;
                    }
                    qVar.D(i13);
                    oVar.l(qVar.f11343a, 0, i13);
                    int i14 = i13 / 4;
                    int i15 = 0;
                    while (true) {
                        if (i15 >= i14) {
                            break;
                        }
                        if (i15 == 1) {
                            qVar.H(4);
                        } else {
                            int f11 = qVar.f();
                            if ((f11 >>> 8) != 3368816 && (f11 != 1751476579 || !z11)) {
                                int[] iArr = f23576r0;
                                for (int i16 = 0; i16 < 29; i16++) {
                                    if (iArr[i16] != f11) {
                                    }
                                }
                                z16 = false;
                                if (!z16) {
                                    z17 = true;
                                    break;
                                }
                            }
                            z16 = true;
                            if (!z16) {
                            }
                        }
                        i15++;
                    }
                    z15 = false;
                    if (!z17) {
                        return false;
                    }
                } else {
                    z15 = false;
                    if (i13 != 0) {
                        oVar.f(i13);
                    }
                }
            } else {
                z12 = r82;
                z13 = true;
                z14 = true;
                break;
            }
            r82 = z15;
            j11 = -1;
        }
        z12 = r82;
        z13 = true;
        z14 = z12;
        if (!z17 || z10 != z14) {
            return z12;
        }
        return z13;
    }

    public static String K(int i10) {
        return d2.y.l("rgba(%d,%d,%d,%.3f)", Integer.valueOf(Color.red(i10)), Integer.valueOf(Color.green(i10)), Integer.valueOf(Color.blue(i10)), Double.valueOf(Color.alpha(i10) / 255.0d));
    }

    public static float L() {
        return ((float) Math.pow((50.0f + 16.0d) / 116.0d, 3.0d)) * 100.0f;
    }

    public static final String a(h1.v vVar, Integer num) {
        if (num != null) {
            return vVar.f15082e.getContext().getString(num.intValue());
        }
        return null;
    }

    public static int b(ti.b bVar, boolean z10) {
        int i10;
        byte b9;
        int i11 = bVar.f31706c;
        int i12 = bVar.f31705b;
        if (z10) {
            i10 = i11;
        } else {
            i10 = i12;
        }
        if (z10) {
            i11 = i12;
        }
        int i13 = 0;
        for (int i14 = 0; i14 < i10; i14++) {
            byte b10 = -1;
            int i15 = 0;
            for (int i16 = 0; i16 < i11; i16++) {
                byte[][] bArr = bVar.f31704a;
                if (z10) {
                    b9 = bArr[i14][i16];
                } else {
                    b9 = bArr[i16][i14];
                }
                if (b9 == b10) {
                    i15++;
                } else {
                    if (i15 >= 5) {
                        i13 += (i15 - 5) + 3;
                    }
                    i15 = 1;
                    b10 = b9;
                }
            }
            if (i15 >= 5) {
                i13 = (i15 - 5) + 3 + i13;
            }
        }
        return i13;
    }

    public static void c(String str) {
        if (d2.y.f11361a >= 18) {
            Trace.beginSection(str);
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:93:0x01da. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:100:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0226  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void d(zh.a aVar, ri.e eVar, ri.i iVar, int i10, ti.b bVar) {
        boolean z10;
        int i11;
        int i12;
        boolean z11;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17 = 0;
        for (byte[] bArr : bVar.f31704a) {
            Arrays.fill(bArr, (byte) -1);
        }
        int length = f23580t0[0].length;
        m(0, 0, bVar);
        int i18 = bVar.f31705b;
        int i19 = i18 - length;
        m(i19, 0, bVar);
        m(0, i19, bVar);
        l(0, 7, bVar);
        int i20 = i18 - 8;
        l(i20, 7, bVar);
        l(0, i20, bVar);
        n(7, 0, bVar);
        int i21 = bVar.f31706c;
        int i22 = i21 - 7;
        n(i22 - 1, 0, bVar);
        n(7, i22, bVar);
        int i23 = i21 - 8;
        if (bVar.a(8, i23) != 0) {
            bVar.b(8, i23, 1);
            int i24 = 5;
            int i25 = iVar.f29704a;
            if (i25 >= 2) {
                int[] iArr = f23583v0[i25 - 1];
                int length2 = iArr.length;
                int i26 = 0;
                while (i26 < length2) {
                    int i27 = iArr[i26];
                    if (i27 >= 0) {
                        int length3 = iArr.length;
                        while (i17 < length3) {
                            int i28 = iArr[i17];
                            if (i28 < 0 || !u(bVar.a(i28, i27))) {
                                i16 = i27;
                            } else {
                                int i29 = i28 - 2;
                                int i30 = i27 - 2;
                                i16 = i27;
                                int i31 = 0;
                                while (i31 < i24) {
                                    int[] iArr2 = f23581u0[i31];
                                    int i32 = length2;
                                    int i33 = 0;
                                    while (i33 < i24) {
                                        bVar.b(i29 + i33, i30 + i31, iArr2[i33]);
                                        i33++;
                                        i29 = i29;
                                        length3 = length3;
                                        i24 = 5;
                                    }
                                    i31++;
                                    length2 = i32;
                                    i24 = 5;
                                }
                            }
                            i17++;
                            i27 = i16;
                            length2 = length2;
                            length3 = length3;
                            i24 = 5;
                        }
                    }
                    i26++;
                    length2 = length2;
                    i17 = 0;
                    i24 = 5;
                }
            }
            int i34 = 8;
            while (i34 < i20) {
                int i35 = i34 + 1;
                int i36 = i35 % 2;
                if (u(bVar.a(i34, 6))) {
                    bVar.b(i34, 6, i36);
                }
                if (u(bVar.a(6, i34))) {
                    bVar.b(6, i34, i36);
                }
                i34 = i35;
            }
            zh.a aVar2 = new zh.a();
            if (i10 >= 0 && i10 < 8) {
                int bits = (eVar.getBits() << 3) | i10;
                aVar2.c(bits, 5);
                aVar2.c(g(bits, 1335), 10);
                zh.a aVar3 = new zh.a();
                aVar3.c(21522, 15);
                if (aVar2.f38383b == aVar3.f38383b) {
                    int i37 = 0;
                    while (true) {
                        int[] iArr3 = aVar2.f38382a;
                        if (i37 >= iArr3.length) {
                            break;
                        }
                        iArr3[i37] = iArr3[i37] ^ aVar3.f38382a[i37];
                        i37++;
                    }
                    if (aVar2.f38383b == 15) {
                        int i38 = 0;
                        while (true) {
                            int i39 = aVar2.f38383b;
                            if (i38 >= i39) {
                                break;
                            }
                            boolean e10 = aVar2.e((i39 - 1) - i38);
                            int[] iArr4 = f23585w0[i38];
                            bVar.c(iArr4[0], iArr4[1], e10);
                            int i40 = 8;
                            if (i38 < 8) {
                                i15 = (i18 - i38) - 1;
                            } else {
                                i15 = 8;
                                i40 = (i38 - 8) + i22;
                            }
                            bVar.c(i15, i40, e10);
                            i38++;
                        }
                        if (i25 >= 7) {
                            zh.a aVar4 = new zh.a();
                            aVar4.c(i25, 6);
                            aVar4.c(g(i25, 7973), 12);
                            if (aVar4.f38383b != 18) {
                                throw new WriterException("should not happen but we got: " + aVar4.f38383b);
                            }
                            int i41 = 17;
                            for (int i42 = 0; i42 < 6; i42++) {
                                for (int i43 = 0; i43 < 3; i43++) {
                                    boolean e11 = aVar4.e(i41);
                                    i41--;
                                    int i44 = (i21 - 11) + i43;
                                    bVar.c(i42, i44, e11);
                                    bVar.c(i44, i42, e11);
                                }
                            }
                        }
                        int i45 = i18 - 1;
                        int i46 = i21 - 1;
                        int i47 = 0;
                        int i48 = -1;
                        while (i45 > 0) {
                            if (i45 == 6) {
                                i45--;
                            }
                            while (i46 >= 0 && i46 < i21) {
                                for (int i49 = 0; i49 < 2; i49++) {
                                    int i50 = i45 - i49;
                                    if (u(bVar.a(i50, i46))) {
                                        if (i47 < aVar.f38383b) {
                                            z10 = aVar.e(i47);
                                            i47++;
                                        } else {
                                            z10 = false;
                                        }
                                        if (i10 != -1) {
                                            switch (i10) {
                                                case 0:
                                                    i11 = i46 + i50;
                                                    z11 = true;
                                                    i12 = i11 & 1;
                                                    if (i12 != 0 ? z11 : false) {
                                                        z10 = !z10;
                                                        break;
                                                    }
                                                    break;
                                                case 1:
                                                    i11 = i46;
                                                    z11 = true;
                                                    i12 = i11 & 1;
                                                    if (i12 != 0 ? z11 : false) {
                                                    }
                                                    break;
                                                case 2:
                                                    i12 = i50 % 3;
                                                    z11 = true;
                                                    if (i12 != 0 ? z11 : false) {
                                                    }
                                                    break;
                                                case 3:
                                                    i12 = (i46 + i50) % 3;
                                                    z11 = true;
                                                    if (i12 != 0 ? z11 : false) {
                                                    }
                                                    break;
                                                case 4:
                                                    i11 = (i50 / 3) + (i46 / 2);
                                                    z11 = true;
                                                    i12 = i11 & 1;
                                                    if (i12 != 0 ? z11 : false) {
                                                    }
                                                    break;
                                                case 5:
                                                    int i51 = i46 * i50;
                                                    i12 = (i51 % 3) + (i51 & 1);
                                                    z11 = true;
                                                    if (i12 != 0 ? z11 : false) {
                                                    }
                                                    break;
                                                case 6:
                                                    int i52 = i46 * i50;
                                                    i13 = i52 & 1;
                                                    i14 = i52 % 3;
                                                    i11 = i14 + i13;
                                                    z11 = true;
                                                    i12 = i11 & 1;
                                                    if (i12 != 0 ? z11 : false) {
                                                    }
                                                    break;
                                                case 7:
                                                    i14 = (i46 * i50) % 3;
                                                    i13 = (i46 + i50) & 1;
                                                    i11 = i14 + i13;
                                                    z11 = true;
                                                    i12 = i11 & 1;
                                                    if (i12 != 0 ? z11 : false) {
                                                    }
                                                    break;
                                                default:
                                                    throw new IllegalArgumentException("Invalid mask pattern: ".concat(String.valueOf(i10)));
                                            }
                                        }
                                        bVar.c(i50, i46, z10);
                                    }
                                }
                                i46 += i48;
                            }
                            i48 = -i48;
                            i46 += i48;
                            i45 -= 2;
                        }
                        if (i47 == aVar.f38383b) {
                            return;
                        }
                        throw new WriterException("Not all bits consumed: " + i47 + '/' + aVar.f38383b);
                    }
                    throw new WriterException("should not happen but we got: " + aVar2.f38383b);
                }
                throw new IllegalArgumentException("Sizes don't match");
            }
            throw new WriterException("Invalid mask pattern");
        }
        throw new WriterException();
    }

    public static void e(Object obj, StringBuilder sb2) {
        int lastIndexOf;
        if (obj == null) {
            sb2.append("null");
            return;
        }
        String simpleName = obj.getClass().getSimpleName();
        if (simpleName.length() <= 0 && (lastIndexOf = (simpleName = obj.getClass().getName()).lastIndexOf(46)) > 0) {
            simpleName = simpleName.substring(lastIndexOf + 1);
        }
        sb2.append(simpleName);
        sb2.append('{');
        sb2.append(Integer.toHexString(System.identityHashCode(obj)));
    }

    public static int g(int i10, int i11) {
        if (i11 != 0) {
            int numberOfLeadingZeros = 32 - Integer.numberOfLeadingZeros(i11);
            int i12 = i10 << (numberOfLeadingZeros - 1);
            while (32 - Integer.numberOfLeadingZeros(i12) >= numberOfLeadingZeros) {
                i12 ^= i11 << ((32 - Integer.numberOfLeadingZeros(i12)) - numberOfLeadingZeros);
            }
            return i12;
        }
        throw new IllegalArgumentException("0 polynomial");
    }

    public static final void h(int i10, int i11) {
        boolean z10;
        String c10;
        if (i10 > 0 && i11 > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            if (i10 != i11) {
                c10 = "Both size " + i10 + " and step " + i11 + " must be greater than zero.";
            } else {
                c10 = androidx.activity.b.c("size ", i10, " must be greater than zero.");
            }
            throw new IllegalArgumentException(c10.toString());
        }
    }

    public static void i(androidx.media3.datasource.a aVar) {
        if (aVar != null) {
            try {
                aVar.close();
            } catch (IOException unused) {
            }
        }
    }

    public static ArrayList k(zh.b bVar) {
        ArrayList arrayList = new ArrayList();
        int i10 = 0;
        int i11 = 0;
        int i12 = bVar.f38385b;
        if (i12 > 0) {
            int i13 = bVar.f38384a;
            sh.m[] mVarArr = new sh.m[8];
            sh.m[] r10 = r(bVar, i12, i13, 0, 0, f23567l0);
            int[] iArr = f23565j0;
            for (int i14 = 0; i14 < 4; i14++) {
                mVarArr[iArr[i14]] = r10[i14];
            }
            sh.m mVar = mVarArr[4];
            if (mVar != null) {
                i10 = (int) mVar.f30824a;
                i11 = (int) mVar.f30825b;
            }
            sh.m[] r11 = r(bVar, i12, i13, i11, i10, f23568m0);
            int[] iArr2 = f23566k0;
            for (int i15 = 0; i15 < 4; i15++) {
                mVarArr[iArr2[i15]] = r11[i15];
            }
            if (mVarArr[0] != null || mVarArr[3] != null) {
                arrayList.add(mVarArr);
            }
        }
        return arrayList;
    }

    public static void l(int i10, int i11, ti.b bVar) {
        for (int i12 = 0; i12 < 8; i12++) {
            int i13 = i10 + i12;
            if (u(bVar.a(i13, i11))) {
                bVar.b(i13, i11, 0);
            } else {
                throw new WriterException();
            }
        }
    }

    public static void m(int i10, int i11, ti.b bVar) {
        for (int i12 = 0; i12 < 7; i12++) {
            int[] iArr = f23580t0[i12];
            for (int i13 = 0; i13 < 7; i13++) {
                bVar.b(i10 + i13, i11 + i12, iArr[i13]);
            }
        }
    }

    public static void n(int i10, int i11, ti.b bVar) {
        for (int i12 = 0; i12 < 7; i12++) {
            int i13 = i11 + i12;
            if (u(bVar.a(i10, i13))) {
                bVar.b(i10, i13, 0);
            } else {
                throw new WriterException();
            }
        }
    }

    public static void o() {
        if (d2.y.f11361a >= 18) {
            Trace.endSection();
        }
    }

    public static void p() {
        int i10 = f23587x0;
        if (i10 > 0) {
            f23587x0 = i10 - 1;
        }
    }

    public static int[] q(zh.b bVar, int i10, int i11, int i12, int[] iArr, int[] iArr2) {
        Arrays.fill(iArr2, 0, iArr2.length, 0);
        int i13 = 0;
        while (bVar.c(i10, i11) && i10 > 0) {
            int i14 = i13 + 1;
            if (i13 >= 3) {
                break;
            }
            i10--;
            i13 = i14;
        }
        int length = iArr.length;
        int i15 = i10;
        int i16 = 0;
        boolean z10 = false;
        while (i10 < i12) {
            if (bVar.c(i10, i11) != z10) {
                iArr2[i16] = iArr2[i16] + 1;
            } else {
                if (i16 == length - 1) {
                    if (G(iArr2, iArr) < 0.42f) {
                        return new int[]{i15, i10};
                    }
                    i15 += iArr2[0] + iArr2[1];
                    int i17 = i16 - 1;
                    System.arraycopy(iArr2, 2, iArr2, 0, i17);
                    iArr2[i17] = 0;
                    iArr2[i16] = 0;
                    i16 = i17;
                } else {
                    i16++;
                }
                iArr2[i16] = 1;
                z10 = !z10;
            }
            i10++;
        }
        if (i16 == length - 1 && G(iArr2, iArr) < 0.42f) {
            return new int[]{i15, i10 - 1};
        }
        return null;
    }

    public static sh.m[] r(zh.b bVar, int i10, int i11, int i12, int i13, int[] iArr) {
        boolean z10;
        int i14;
        int i15;
        sh.m[] mVarArr = new sh.m[4];
        int[] iArr2 = new int[iArr.length];
        int i16 = i12;
        while (true) {
            if (i16 < i10) {
                int[] q10 = q(bVar, i13, i16, i11, iArr, iArr2);
                if (q10 != null) {
                    int i17 = i16;
                    int[] iArr3 = q10;
                    int i18 = i17;
                    while (true) {
                        if (i18 > 0) {
                            int i19 = i18 - 1;
                            int[] q11 = q(bVar, i13, i19, i11, iArr, iArr2);
                            if (q11 != null) {
                                iArr3 = q11;
                                i18 = i19;
                            } else {
                                i15 = i19 + 1;
                                break;
                            }
                        } else {
                            i15 = i18;
                            break;
                        }
                    }
                    float f10 = i15;
                    mVarArr[0] = new sh.m(iArr3[0], f10);
                    mVarArr[1] = new sh.m(iArr3[1], f10);
                    z10 = true;
                    i16 = i15;
                } else {
                    i16 += 5;
                }
            } else {
                z10 = false;
                break;
            }
        }
        int i20 = i16 + 1;
        if (z10) {
            int[] iArr4 = {(int) mVarArr[0].f30824a, (int) mVarArr[1].f30824a};
            int i21 = i20;
            int i22 = 0;
            while (true) {
                if (i21 < i10) {
                    i14 = i22;
                    int[] q12 = q(bVar, iArr4[0], i21, i11, iArr, iArr2);
                    if (q12 != null && Math.abs(iArr4[0] - q12[0]) < 5 && Math.abs(iArr4[1] - q12[1]) < 5) {
                        iArr4 = q12;
                        i22 = 0;
                    } else {
                        if (i14 > 25) {
                            break;
                        }
                        i22 = i14 + 1;
                    }
                    i21++;
                } else {
                    i14 = i22;
                    break;
                }
            }
            i20 = i21 - (i14 + 1);
            float f11 = i20;
            mVarArr[2] = new sh.m(iArr4[0], f11);
            mVarArr[3] = new sh.m(iArr4[1], f11);
        }
        if (i20 - i16 < 10) {
            Arrays.fill(mVarArr, (Object) null);
        }
        return mVarArr;
    }

    public static final /* synthetic */ Point s(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        int[] iArr = {0, 0};
        view.getLocationOnScreen(iArr);
        return new Point(iArr[0], iArr[1]);
    }

    public static int t(float f10) {
        boolean z10;
        float f11;
        boolean z11;
        float f12;
        if (f10 < 1.0f) {
            return -16777216;
        }
        if (f10 > 99.0f) {
            return -1;
        }
        float f13 = (f10 + 16.0f) / 116.0f;
        if (f10 > 8.0f) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            f11 = f13 * f13 * f13;
        } else {
            f11 = f10 / 903.2963f;
        }
        float f14 = f13 * f13 * f13;
        if (f14 > 0.008856452f) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (z11) {
            f12 = f14;
        } else {
            f12 = ((f13 * 116.0f) - 16.0f) / 903.2963f;
        }
        if (!z11) {
            f14 = ((f13 * 116.0f) - 16.0f) / 903.2963f;
        }
        float[] fArr = g0;
        return m0.a.a(f12 * fArr[0], f11 * fArr[1], f14 * fArr[2]);
    }

    public static boolean u(int i10) {
        if (i10 == -1) {
            return true;
        }
        return false;
    }

    public static float v(int i10) {
        float pow;
        float f10 = i10 / 255.0f;
        if (f10 <= 0.04045f) {
            pow = f10 / 12.92f;
        } else {
            pow = (float) Math.pow((f10 + 0.055f) / 1.055f, 2.4000000953674316d);
        }
        return pow * 100.0f;
    }

    public static void x(String str) {
        if (Log.isLoggable("FIAM.Display", 3)) {
            Log.d("FIAM.Display", str);
        }
    }

    public static void z(String str) {
        if (Log.isLoggable("FIAM.Headless", 3)) {
            Log.d("FIAM.Headless", str);
        }
    }

    public void I(v.a aVar, float f10) {
        float f11;
        CardView.a aVar2 = (CardView.a) aVar;
        v.b bVar = (v.b) aVar2.f2785a;
        boolean useCompatPadding = CardView.this.getUseCompatPadding();
        CardView cardView = CardView.this;
        boolean preventCornerOverlap = cardView.getPreventCornerOverlap();
        if (f10 != bVar.f32819e || bVar.f32820f != useCompatPadding || bVar.f32821g != preventCornerOverlap) {
            bVar.f32819e = f10;
            bVar.f32820f = useCompatPadding;
            bVar.f32821g = preventCornerOverlap;
            bVar.c(null);
            bVar.invalidateSelf();
        }
        if (!cardView.getUseCompatPadding()) {
            aVar2.a(0, 0, 0, 0);
            return;
        }
        Drawable drawable = aVar2.f2785a;
        float f12 = ((v.b) drawable).f32819e;
        float f13 = ((v.b) drawable).f32815a;
        if (cardView.getPreventCornerOverlap()) {
            f11 = (float) (((1.0d - v.c.f32825a) * f13) + f12);
        } else {
            int i10 = v.c.f32826b;
            f11 = f12;
        }
        int ceil = (int) Math.ceil(f11);
        int ceil2 = (int) Math.ceil(v.c.a(f12, f13, cardView.getPreventCornerOverlap()));
        aVar2.a(ceil, ceil2, ceil, ceil2);
    }

    @Override // yq.b
    public Object apply(Object obj, Object obj2) {
        return new Pair(Boolean.valueOf(((Boolean) obj).booleanValue()), Boolean.valueOf(((Boolean) obj2).booleanValue()));
    }

    @Override // dagger.android.a
    public /* bridge */ /* synthetic */ void f(Object obj) {
    }

    public long j() {
        return System.currentTimeMillis();
    }

    @Override // yq.k
    public boolean test(Object obj) {
        n9.j it = (n9.j) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.isUnregistered();
    }

    @Override // lh.m
    public Object w() {
        return new LinkedHashSet();
    }

    @Override // yq.f
    public Object y(Object obj, Object obj2, Object obj3) {
        return new yr.l(obj, obj2, obj3);
    }

    @Override // yq.j
    public Object apply(Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return ir.o.f17504a;
    }
}
