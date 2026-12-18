package info.freelibrary.util.warnings;

/**
 * Constants for Checkstyle's checks, for use in {@code @SuppressWarnings} annotations, e.g.,
 * <code>@SuppressWarnings(Checkstyle.MAGIC_NUMBER)</code>. Checkstyle only reads these annotations when its
 * configuration has a {@code SuppressWarningsHolder} module under {@code TreeWalker} and a
 * {@code SuppressWarningsFilter} module.
 *
 * <p>
 * An annotation suppresses a check's violations on the lines of the element it's on. The constants cover the checks in
 * Checkstyle 14.5.0 whose violations can fall on those lines. They leave out checks that report on imports, the package
 * declaration or the file as a whole, such as {@code FileLength}, since an annotation can't cover those.
 * </p>
 */
@SuppressWarnings({PMD.LONG_VARIABLE})
public final class Checkstyle {

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/naming/abbreviationaswordinname.html">Checkstyle</a>. */
    public static final String ABBREVIATION_AS_WORD_IN_NAME = "checkstyle:AbbreviationAsWordInName";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/naming/abstractclassname.html">Checkstyle</a>. */
    public static final String ABSTRACT_CLASS_NAME = "checkstyle:AbstractClassName";

    /**
     * Cf. <a href="https://checkstyle.sourceforge.io/checks/modifier/annotateddeclarationvisibility.html">
     * Checkstyle</a>.
     */
    public static final String ANNOTATED_DECL_VISIBILITY = "checkstyle:AnnotatedDeclarationVisibility";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/annotation/annotationlocation.html">Checkstyle</a>. */
    public static final String ANNOTATION_LOCATION = "checkstyle:AnnotationLocation";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/annotation/annotationonsameline.html">Checkstyle</a>. */
    public static final String ANNOTATION_ON_SAME_LINE = "checkstyle:AnnotationOnSameLine";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/annotation/annotationusestyle.html">Checkstyle</a>. */
    public static final String ANNOTATION_USE_STYLE = "checkstyle:AnnotationUseStyle";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/sizes/anoninnerlength.html">Checkstyle</a>. */
    public static final String ANON_INNER_LENGTH = "checkstyle:AnonInnerLength";

    /**
     * Cf. <a href="https://checkstyle.sourceforge.io/checks/whitespace/arraybracketnowhitespace.html">Checkstyle</a>.
     */
    public static final String ARRAY_BRACKET_NO_WHITESPACE = "checkstyle:ArrayBracketNoWhitespace";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/coding/arraytrailingcomma.html">Checkstyle</a>. */
    public static final String ARRAY_TRAILING_COMMA = "checkstyle:ArrayTrailingComma";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/misc/arraytypestyle.html">Checkstyle</a>. */
    public static final String ARRAY_TYPE_STYLE = "checkstyle:ArrayTypeStyle";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/javadoc/atclauseorder.html">Checkstyle</a>. */
    public static final String ATCLAUSE_ORDER = "checkstyle:AtclauseOrder";

    /**
     * Cf. <a href="https://checkstyle.sourceforge.io/checks/coding/avoiddoublebraceinitialization.html">Checkstyle</a>.
     */
    public static final String AVOID_DOUBLE_BRACE_INIT = "checkstyle:AvoidDoubleBraceInitialization";

    /**
     * Cf. <a href="https://checkstyle.sourceforge.io/checks/misc/avoidescapedunicodecharacters.html">Checkstyle</a>.
     */
    public static final String AVOID_ESCAPED_UNICODE_CHARS = "checkstyle:AvoidEscapedUnicodeCharacters";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/coding/avoidinlineconditionals.html">Checkstyle</a>. */
    public static final String AVOID_INLINE_CONDITIONALS = "checkstyle:AvoidInlineConditionals";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/blocks/avoidnestedblocks.html">Checkstyle</a>. */
    public static final String AVOID_NESTED_BLOCKS = "checkstyle:AvoidNestedBlocks";

    /**
     * Cf. <a href="https://checkstyle.sourceforge.io/checks/coding/avoidnoargumentsuperconstructorcall.html">
     * Checkstyle</a>.
     */
    public static final String AVOID_NO_ARG_SUPER_CTOR_CALL = "checkstyle:AvoidNoArgumentSuperConstructorCall";

    /**
     * Cf. <a href="https://checkstyle.sourceforge.io/checks/imports/avoidstarimport.html">Checkstyle</a>.
     *
     * <p>
     * Checkstyle reports this check on import statements, which a {@code @SuppressWarnings} annotation can't cover, so
     * this constant has no effect in one. It's kept so code that uses it still compiles.
     * </p>
     */
    public static final String AVOID_STAR_IMPORT = "checkstyle:AvoidStarImport";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/javadoc/blockcommentendposition.html">Checkstyle</a>. */
    public static final String BLOCK_COMMENT_END_POSITION = "checkstyle:BlockCommentEndPosition";

    /**
     * Cf. <a href="https://checkstyle.sourceforge.io/checks/metrics/booleanexpressioncomplexity.html">Checkstyle</a>.
     */
    public static final String BOOLEAN_EXPR_COMPLEXITY = "checkstyle:BooleanExpressionComplexity";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/naming/catchparametername.html">Checkstyle</a>. */
    public static final String CATCH_PARAMETER_NAME = "checkstyle:CatchParameterName";

    /**
     * Cf. <a href="https://checkstyle.sourceforge.io/checks/metrics/classdataabstractioncoupling.html">Checkstyle</a>.
     */
    public static final String CLASS_DATA_ABSTRACTION_COUPLING = "checkstyle:ClassDataAbstractionCoupling";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/metrics/classfanoutcomplexity.html">Checkstyle</a>. */
    public static final String CLASS_FAN_OUT_COMPLEXITY = "checkstyle:ClassFanOutComplexity";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/misc/classheaderwrapopenjdk.html">Checkstyle</a>. */
    public static final String CLASS_HEADER_WRAP_OPENJDK = "checkstyle:ClassHeaderWrapOpenjdk";

    /**
     * Cf. <a href="https://checkstyle.sourceforge.io/checks/modifier/classmemberimpliedmodifier.html">Checkstyle</a>.
     */
    public static final String CLASS_MEMBER_IMPLIED_MODIFIER = "checkstyle:ClassMemberImpliedModifier";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/naming/classtypeparametername.html">Checkstyle</a>. */
    public static final String CLASS_TYPE_PARAMETER_NAME = "checkstyle:ClassTypeParameterName";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/misc/commentsindentation.html">Checkstyle</a>. */
    public static final String COMMENTS_INDENTATION = "checkstyle:CommentsIndentation";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/naming/constantname.html">Checkstyle</a>. */
    public static final String CONSTANT_NAME = "checkstyle:ConstantName";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/coding/covariantequals.html">Checkstyle</a>. */
    public static final String COVARIANT_EQUALS = "checkstyle:CovariantEquals";

    /**
     * Cf. <a href="https://checkstyle.sourceforge.io/checks/coding/constructorsdeclarationgrouping.html">
     * Checkstyle</a>.
     */
    public static final String CTORS_DECL_GROUPING = "checkstyle:ConstructorsDeclarationGrouping";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/metrics/cyclomaticcomplexity.html">Checkstyle</a>. */
    public static final String CYCLOMATIC_COMPLEXITY = "checkstyle:CyclomaticComplexity";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/coding/declarationorder.html">Checkstyle</a>. */
    public static final String DECLARATION_ORDER = "checkstyle:DeclarationOrder";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/coding/defaultcomeslast.html">Checkstyle</a>. */
    public static final String DEFAULT_COMES_LAST = "checkstyle:DefaultComesLast";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/misc/descendanttoken.html">Checkstyle</a>. */
    public static final String DESCENDANT_TOKEN = "checkstyle:DescendantToken";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/design/designforextension.html">Checkstyle</a>. */
    public static final String DESIGN_FOR_EXTENSION = "checkstyle:DesignForExtension";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/blocks/emptyblock.html">Checkstyle</a>. */
    public static final String EMPTY_BLOCK = "checkstyle:EmptyBlock";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/blocks/emptycatchblock.html">Checkstyle</a>. */
    public static final String EMPTY_CATCH_BLOCK = "checkstyle:EmptyCatchBlock";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/whitespace/emptyforinitializerpad.html">Checkstyle</a>. */
    public static final String EMPTY_FOR_INITIALIZER_PAD = "checkstyle:EmptyForInitializerPad";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/whitespace/emptyforiteratorpad.html">Checkstyle</a>. */
    public static final String EMPTY_FOR_ITERATOR_PAD = "checkstyle:EmptyForIteratorPad";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/whitespace/emptylineseparator.html">Checkstyle</a>. */
    public static final String EMPTY_LINE_SEPARATOR = "checkstyle:EmptyLineSeparator";

    /**
     * Cf. <a href="https://checkstyle.sourceforge.io/checks/whitespace/emptylinewrappinginblock.html">Checkstyle</a>.
     */
    public static final String EMPTY_LINE_WRAPPING_IN_BLOCK = "checkstyle:EmptyLineWrappingInBlock";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/coding/emptystatement.html">Checkstyle</a>. */
    public static final String EMPTY_STATEMENT = "checkstyle:EmptyStatement";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/coding/equalsavoidnull.html">Checkstyle</a>. */
    public static final String EQUALS_AVOID_NULL = "checkstyle:EqualsAvoidNull";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/coding/equalshashcode.html">Checkstyle</a>. */
    public static final String EQUALS_HASH_CODE = "checkstyle:EqualsHashCode";

    /**
     * Cf. <a href="https://checkstyle.sourceforge.io/checks/coding/exceptionthrowshouldusecontext.html">Checkstyle</a>.
     */
    public static final String EXCEPTION_THROW_SHOULD_USE_CONTEXT = "checkstyle:ExceptionThrowShouldUseContext";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/sizes/executablestatementcount.html">Checkstyle</a>. */
    public static final String EXECUTABLE_STATEMENT_COUNT = "checkstyle:ExecutableStatementCount";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/coding/explicitinitialization.html">Checkstyle</a>. */
    public static final String EXPLICIT_INITIALIZATION = "checkstyle:ExplicitInitialization";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/coding/expressionoverblocklambda.html">Checkstyle</a>. */
    public static final String EXPRESSION_OVER_BLOCK_LAMBDA = "checkstyle:ExpressionOverBlockLambda";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/coding/fallthrough.html">Checkstyle</a>. */
    public static final String FALL_THROUGH = "checkstyle:FallThrough";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/whitespace/filetabcharacter.html">Checkstyle</a>. */
    public static final String FILE_TAB_CHARACTER = "checkstyle:FileTabCharacter";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/design/finalclass.html">Checkstyle</a>. */
    public static final String FINAL_CLASS = "checkstyle:FinalClass";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/coding/finallocalvariable.html">Checkstyle</a>. */
    public static final String FINAL_LOCAL_VARIABLE = "checkstyle:FinalLocalVariable";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/misc/finalparameters.html">Checkstyle</a>. */
    public static final String FINAL_PARAMETERS = "checkstyle:FinalParameters";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/coding/finalpatternvariable.html">Checkstyle</a>. */
    public static final String FINAL_PATTERN_VARIABLE = "checkstyle:FinalPatternVariable";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/whitespace/genericwhitespace.html">Checkstyle</a>. */
    public static final String GENERIC_WHITESPACE = "checkstyle:GenericWhitespace";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/naming/googlemethodname.html">Checkstyle</a>. */
    public static final String GOOGLE_METHOD_NAME = "checkstyle:GoogleMethodName";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/naming/googlenonconstantfieldname.html">Checkstyle</a>. */
    public static final String GOOGLE_NON_CONSTANT_FIELD_NAME = "checkstyle:GoogleNonConstantFieldName";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/blocks/googlerightcurly.html">Checkstyle</a>. */
    public static final String GOOGLE_RIGHT_CURLY = "checkstyle:GoogleRightCurly";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/misc/hexliteralcase.html">Checkstyle</a>. */
    public static final String HEX_LITERAL_CASE = "checkstyle:HexLiteralCase";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/coding/hiddenfield.html">Checkstyle</a>. */
    public static final String HIDDEN_FIELD = "checkstyle:HiddenField";

    /**
     * Cf. <a href="https://checkstyle.sourceforge.io/checks/design/hideutilityclassconstructor.html">Checkstyle</a>.
     */
    public static final String HIDE_UTILITY_CLASS_CONSTRUCTOR = "checkstyle:HideUtilityClassConstructor";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/javadoc/illegalblocktag.html">Checkstyle</a>. */
    public static final String ILLEGAL_BLOCK_TAG = "checkstyle:IllegalBlockTag";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/coding/illegalcatch.html">Checkstyle</a>. */
    public static final String ILLEGAL_CATCH = "checkstyle:IllegalCatch";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/naming/illegalidentifiername.html">Checkstyle</a>. */
    public static final String ILLEGAL_IDENTIFIER_NAME = "checkstyle:IllegalIdentifierName";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/coding/illegalinstantiation.html">Checkstyle</a>. */
    public static final String ILLEGAL_INSTANTIATION = "checkstyle:IllegalInstantiation";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/coding/illegalsymbol.html">Checkstyle</a>. */
    public static final String ILLEGAL_SYMBOL = "checkstyle:IllegalSymbol";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/coding/illegalthrows.html">Checkstyle</a>. */
    public static final String ILLEGAL_THROWS = "checkstyle:IllegalThrows";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/coding/illegaltoken.html">Checkstyle</a>. */
    public static final String ILLEGAL_TOKEN = "checkstyle:IllegalToken";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/coding/illegaltokentext.html">Checkstyle</a>. */
    public static final String ILLEGAL_TOKEN_TEXT = "checkstyle:IllegalTokenText";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/coding/illegaltype.html">Checkstyle</a>. */
    public static final String ILLEGAL_TYPE = "checkstyle:IllegalType";

    /**
     * Cf. <a href="https://checkstyle.sourceforge.io/checks/javadoc/inappropriatejavadocblocktagsonfield.html">
     * Checkstyle</a>.
     */
    public static final String INAPPROPRIATE_JAVADOC_BLOCK_TAGS_ON_FIELD =
      "checkstyle:InappropriateJavadocBlockTagsOnField";

    /**
     * Cf. <a href="https://checkstyle.sourceforge.io/checks/javadoc/inappropriatejavadocblocktagsonpackage.html">
     * Checkstyle</a>.
     */
    public static final String INAPPROPRIATE_JAVADOC_BLOCK_TAGS_ON_PKG =
      "checkstyle:InappropriateJavadocBlockTagsOnPackage";

    /**
     * Cf. <a href="https://checkstyle.sourceforge.io/checks/javadoc/inappropriatejavadocblocktagsontype.html">
     * Checkstyle</a>.
     */
    public static final String INAPPROPRIATE_JAVADOC_BLOCK_TAGS_ON_TYPE =
      "checkstyle:InappropriateJavadocBlockTagsOnType";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/misc/indentation.html">Checkstyle</a>. */
    public static final String INDENTATION = "checkstyle:Indentation";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/coding/innerassignment.html">Checkstyle</a>. */
    public static final String INNER_ASSIGNMENT = "checkstyle:InnerAssignment";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/design/innertypelast.html">Checkstyle</a>. */
    public static final String INNER_TYPE_LAST = "checkstyle:InnerTypeLast";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/design/interfaceistype.html">Checkstyle</a>. */
    public static final String INTERFACE_IS_TYPE = "checkstyle:InterfaceIsType";

    /**
     * Cf. <a href="https://checkstyle.sourceforge.io/checks/modifier/interfacememberimpliedmodifier.html">
     * Checkstyle</a>.
     */
    public static final String INTERFACE_MEMBER_IMPLIED_MODIFIER = "checkstyle:InterfaceMemberImpliedModifier";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/naming/interfacetypeparametername.html">Checkstyle</a>. */
    public static final String INTERFACE_TYPE_PARAMETER_NAME = "checkstyle:InterfaceTypeParameterName";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/javadoc/invalidjavadocposition.html">Checkstyle</a>. */
    public static final String INVALID_JAVADOC_POSITION = "checkstyle:InvalidJavadocPosition";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/javadoc/javadocblocktaglocation.html">Checkstyle</a>. */
    public static final String JAVADOC_BLOCK_TAG_LOCATION = "checkstyle:JavadocBlockTagLocation";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/javadoc/javadoccontentlocation.html">Checkstyle</a>. */
    public static final String JAVADOC_CONTENT_LOCATION = "checkstyle:JavadocContentLocation";

    /**
     * Cf. <a href="https://checkstyle.sourceforge.io/checks/javadoc/javadocendcommentdelimiter.html">Checkstyle</a>.
     */
    public static final String JAVADOC_END_COMMENT_DELIMITER = "checkstyle:JavadocEndCommentDelimiter";

    /**
     * Cf. <a href="https://checkstyle.sourceforge.io/checks/javadoc/javadocleadingasteriskalign.html">Checkstyle</a>.
     */
    public static final String JAVADOC_LEADING_ASTERISK_ALIGN = "checkstyle:JavadocLeadingAsteriskAlign";

    /**
     * Cf. <a href="https://checkstyle.sourceforge.io/checks/javadoc/javadoclinkfirstoccurrence.html">Checkstyle</a>.
     */
    public static final String JAVADOC_LINK_FIRST_OCCURRENCE = "checkstyle:JavadocLinkFirstOccurrence";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/javadoc/javadoclinkwellknownapi.html">Checkstyle</a>. */
    public static final String JAVADOC_LINK_WELL_KNOWN_API = "checkstyle:JavadocLinkWellKnownApi";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/javadoc/javadocmethod.html">Checkstyle</a>. */
    public static final String JAVADOC_METHOD = "checkstyle:JavadocMethod";

    /**
     * Cf. <a href="https://checkstyle.sourceforge.io/checks/javadoc/javadocmissingleadingasterisk.html">Checkstyle</a>.
     */
    public static final String JAVADOC_MISSING_LEADING_ASTERISK = "checkstyle:JavadocMissingLeadingAsterisk";

    /**
     * Cf. <a href="https://checkstyle.sourceforge.io/checks/javadoc/javadocmissingwhitespaceafterasterisk.html">
     * Checkstyle</a>.
     */
    public static final String JAVADOC_MISSING_WS_AFTER_ASTERISK = "checkstyle:JavadocMissingWhitespaceAfterAsterisk";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/javadoc/javadocnoerrorinthrowstag.html">Checkstyle</a>. */
    public static final String JAVADOC_NO_ERROR_IN_THROWS_TAG = "checkstyle:JavadocNoErrorInThrowsTag";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/javadoc/javadocparagraph.html">Checkstyle</a>. */
    public static final String JAVADOC_PARAGRAPH = "checkstyle:JavadocParagraph";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/javadoc/javadocparamorder.html">Checkstyle</a>. */
    public static final String JAVADOC_PARAM_ORDER = "checkstyle:JavadocParamOrder";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/javadoc/javadocregexp.html">Checkstyle</a>. */
    public static final String JAVADOC_REGEXP = "checkstyle:JavadocRegexp";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/javadoc/javadocseetagorder.html">Checkstyle</a>. */
    public static final String JAVADOC_SEE_TAG_ORDER = "checkstyle:JavadocSeeTagOrder";

    /**
     * Cf. <a href="https://checkstyle.sourceforge.io/checks/javadoc/javadoctagcontinuationindentation.html">
     * Checkstyle</a>.
     */
    public static final String JAVADOC_TAG_CONTINUATION_INDENTATION = "checkstyle:JavadocTagContinuationIndentation";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/javadoc/javadocthrowsorder.html">Checkstyle</a>. */
    public static final String JAVADOC_THROWS_ORDER = "checkstyle:JavadocThrowsOrder";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/javadoc/javadoctype.html">Checkstyle</a>. */
    public static final String JAVADOC_TYPE = "checkstyle:JavadocType";

    /**
     * Cf. <a href="https://checkstyle.sourceforge.io/checks/javadoc/javadocutilizingtrailingspace.html">Checkstyle</a>.
     */
    public static final String JAVADOC_UTILIZING_TRAILING_SPACE = "checkstyle:JavadocUtilizingTrailingSpace";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/javadoc/javadocvariable.html">Checkstyle</a>. */
    public static final String JAVADOC_VARIABLE = "checkstyle:JavadocVariable";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/metrics/javancss.html">Checkstyle</a>. */
    public static final String JAVA_NCSS = "checkstyle:JavaNCSS";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/sizes/lambdabodylength.html">Checkstyle</a>. */
    public static final String LAMBDA_BODY_LENGTH = "checkstyle:LambdaBodyLength";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/naming/lambdaparametername.html">Checkstyle</a>. */
    public static final String LAMBDA_PARAMETER_NAME = "checkstyle:LambdaParameterName";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/blocks/leftcurly.html">Checkstyle</a>. */
    public static final String LEFT_CURLY = "checkstyle:LeftCurly";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/misc/lineending.html">Checkstyle</a>. */
    public static final String LINE_ENDING = "checkstyle:LineEnding";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/sizes/linelength.html">Checkstyle</a>. */
    public static final String LINE_LENGTH = "checkstyle:LineLength";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/naming/localfinalvariablename.html">Checkstyle</a>. */
    public static final String LOCAL_FINAL_VARIABLE_NAME = "checkstyle:LocalFinalVariableName";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/naming/localvariablename.html">Checkstyle</a>. */
    public static final String LOCAL_VARIABLE_NAME = "checkstyle:LocalVariableName";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/coding/magicnumber.html">Checkstyle</a>. */
    public static final String MAGIC_NUMBER = "checkstyle:MagicNumber";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/coding/matchxpath.html">Checkstyle</a>. */
    public static final String MATCH_XPATH = "checkstyle:MatchXpath";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/naming/membername.html">Checkstyle</a>. */
    public static final String MEMBER_NAME = "checkstyle:MemberName";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/sizes/methodcount.html">Checkstyle</a>. */
    public static final String METHOD_COUNT = "checkstyle:MethodCount";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/sizes/methodlength.html">Checkstyle</a>. */
    public static final String METHOD_LENGTH = "checkstyle:MethodLength";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/naming/methodname.html">Checkstyle</a>. */
    public static final String METHOD_NAME = "checkstyle:MethodName";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/whitespace/methodparampad.html">Checkstyle</a>. */
    public static final String METHOD_PARAM_PAD = "checkstyle:MethodParamPad";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/naming/methodtypeparametername.html">Checkstyle</a>. */
    public static final String METHOD_TYPE_PARAMETER_NAME = "checkstyle:MethodTypeParameterName";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/coding/missingctor.html">Checkstyle</a>. */
    public static final String MISSING_CTOR = "checkstyle:MissingCtor";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/annotation/missingdeprecated.html">Checkstyle</a>. */
    public static final String MISSING_DEPRECATED = "checkstyle:MissingDeprecated";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/javadoc/missingjavadocmethod.html">Checkstyle</a>. */
    public static final String MISSING_JAVADOC_METHOD = "checkstyle:MissingJavadocMethod";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/javadoc/missingjavadocpackage.html">Checkstyle</a>. */
    public static final String MISSING_JAVADOC_PACKAGE = "checkstyle:MissingJavadocPackage";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/javadoc/missingjavadoctype.html">Checkstyle</a>. */
    public static final String MISSING_JAVADOC_TYPE = "checkstyle:MissingJavadocType";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/coding/missingnullcaseinswitch.html">Checkstyle</a>. */
    public static final String MISSING_NULL_CASE_IN_SWITCH = "checkstyle:MissingNullCaseInSwitch";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/annotation/missingoverride.html">Checkstyle</a>. */
    public static final String MISSING_OVERRIDE = "checkstyle:MissingOverride";

    /**
     * Cf. <a href="https://checkstyle.sourceforge.io/checks/annotation/missingoverrideonrecordaccessor.html">
     * Checkstyle</a>.
     */
    public static final String MISSING_OVERRIDE_ON_RECORD_ACCESSOR = "checkstyle:MissingOverrideOnRecordAccessor";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/coding/missingswitchdefault.html">Checkstyle</a>. */
    public static final String MISSING_SWITCH_DEFAULT = "checkstyle:MissingSwitchDefault";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/coding/modifiedcontrolvariable.html">Checkstyle</a>. */
    public static final String MODIFIED_CONTROL_VARIABLE = "checkstyle:ModifiedControlVariable";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/modifier/modifierorder.html">Checkstyle</a>. */
    public static final String MODIFIER_ORDER = "checkstyle:ModifierOrder";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/modules/moduledirectiveorder.html">Checkstyle</a>. */
    public static final String MODULE_DIRECTIVE_ORDER = "checkstyle:ModuleDirectiveOrder";

    /**
     * Cf. <a href="https://checkstyle.sourceforge.io/checks/misc/multilinecommentleadingasteriskpresence.html">
     * Checkstyle</a>.
     */
    public static final String MULTILINE_COMMENT_LEADING_ASTERISK_PRESENCE =
      "checkstyle:MultilineCommentLeadingAsteriskPresence";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/coding/multiplestringliterals.html">Checkstyle</a>. */
    public static final String MULTIPLE_STRING_LITERALS = "checkstyle:MultipleStringLiterals";

    /**
     * Cf. <a href="https://checkstyle.sourceforge.io/checks/coding/multiplevariabledeclarations.html">Checkstyle</a>.
     */
    public static final String MULTIPLE_VARIABLE_DECLARATIONS = "checkstyle:MultipleVariableDeclarations";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/design/mutableexception.html">Checkstyle</a>. */
    public static final String MUTABLE_EXCEPTION = "checkstyle:MutableException";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/blocks/needbraces.html">Checkstyle</a>. */
    public static final String NEED_BRACES = "checkstyle:NeedBraces";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/coding/nestedfordepth.html">Checkstyle</a>. */
    public static final String NESTED_FOR_DEPTH = "checkstyle:NestedForDepth";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/coding/nestedifdepth.html">Checkstyle</a>. */
    public static final String NESTED_IF_DEPTH = "checkstyle:NestedIfDepth";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/coding/nestedtrydepth.html">Checkstyle</a>. */
    public static final String NESTED_TRY_DEPTH = "checkstyle:NestedTryDepth";

    /**
     * Cf. <a href="https://checkstyle.sourceforge.io/checks/javadoc/nonemptyatclausedescription.html">Checkstyle</a>.
     */
    public static final String NON_EMPTY_ATCLAUSE_DESCRIPTION = "checkstyle:NonEmptyAtclauseDescription";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/coding/noarraytrailingcomma.html">Checkstyle</a>. */
    public static final String NO_ARRAY_TRAILING_COMMA = "checkstyle:NoArrayTrailingComma";

    /**
     * Cf. <a href="https://checkstyle.sourceforge.io/checks/coding/nocausegetmessageinexceptionconstructor.html">
     * Checkstyle</a>.
     */
    public static final String NO_CAUSE_GET_MESSAGE_IN_EXCEPTION_CTOR =
      "checkstyle:NoCauseGetMessageInExceptionConstructor";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/coding/noclone.html">Checkstyle</a>. */
    public static final String NO_CLONE = "checkstyle:NoClone";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/coding/noenumtrailingcomma.html">Checkstyle</a>. */
    public static final String NO_ENUM_TRAILING_COMMA = "checkstyle:NoEnumTrailingComma";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/coding/nofinalizer.html">Checkstyle</a>. */
    public static final String NO_FINALIZER = "checkstyle:NoFinalizer";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/whitespace/nolinewrap.html">Checkstyle</a>. */
    public static final String NO_LINE_WRAP = "checkstyle:NoLineWrap";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/whitespace/nowhitespaceafter.html">Checkstyle</a>. */
    public static final String NO_WHITESPACE_AFTER = "checkstyle:NoWhitespaceAfter";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/whitespace/nowhitespacebefore.html">Checkstyle</a>. */
    public static final String NO_WHITESPACE_BEFORE = "checkstyle:NoWhitespaceBefore";

    /**
     * Cf. <a href="https://checkstyle.sourceforge.io/checks/whitespace/nowhitespacebeforecasedefaultcolon.html">
     * Checkstyle</a>.
     */
    public static final String NO_WS_BEFORE_CASE_DEFAULT_COLON = "checkstyle:NoWhitespaceBeforeCaseDefaultColon";

    /**
     * Cf. <a href="https://checkstyle.sourceforge.io/checks/misc/numericalprefixesinfixessuffixescharactercase.html">
     * Checkstyle</a>.
     */
    public static final String NUMERICAL_PREFIXES_INFIXES_SUFFIXES_CHAR_CASE =
      "checkstyle:NumericalPrefixesInfixesSuffixesCharacterCase";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/metrics/npathcomplexity.html">Checkstyle</a>. */
    public static final String N_PATH_COMPLEXITY = "checkstyle:NPathComplexity";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/coding/onestatementperline.html">Checkstyle</a>. */
    public static final String ONE_STATEMENT_PER_LINE = "checkstyle:OneStatementPerLine";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/design/onetoplevelclass.html">Checkstyle</a>. */
    public static final String ONE_TOP_LEVEL_CLASS = "checkstyle:OneTopLevelClass";

    /**
     * Cf. <a href="https://checkstyle.sourceforge.io/checks/annotation/openjdkannotationlocation.html">Checkstyle</a>.
     */
    public static final String OPENJDK_ANNOTATION_LOCATION = "checkstyle:OpenjdkAnnotationLocation";

    /**
     * Cf. <a href="https://checkstyle.sourceforge.io/checks/whitespace/openjdkmethodparameteralignment.html">
     * Checkstyle</a>.
     */
    public static final String OPENJDK_METHOD_PARAM_ALIGNMENT = "checkstyle:OpenjdkMethodParameterAlignment";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/misc/openjdkmethodthrowsalignment.html">Checkstyle</a>. */
    public static final String OPENJDK_METHOD_THROWS_ALIGNMENT = "checkstyle:OpenjdkMethodThrowsAlignment";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/whitespace/operatorwrap.html">Checkstyle</a>. */
    public static final String OPERATOR_WRAP = "checkstyle:OperatorWrap";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/misc/outertypefilename.html">Checkstyle</a>. */
    public static final String OUTER_TYPE_FILENAME = "checkstyle:OuterTypeFilename";

    /**
     * Cf. <a href="https://checkstyle.sourceforge.io/checks/coding/overloadmethodsdeclarationorder.html">
     * Checkstyle</a>.
     */
    public static final String OVERLOAD_METHODS_DECL_ORDER = "checkstyle:OverloadMethodsDeclarationOrder";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/coding/parameterassignment.html">Checkstyle</a>. */
    public static final String PARAMETER_ASSIGNMENT = "checkstyle:ParameterAssignment";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/naming/parametername.html">Checkstyle</a>. */
    public static final String PARAMETER_NAME = "checkstyle:ParameterName";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/sizes/parameternumber.html">Checkstyle</a>. */
    public static final String PARAMETER_NUMBER = "checkstyle:ParameterNumber";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/whitespace/parenpad.html">Checkstyle</a>. */
    public static final String PAREN_PAD = "checkstyle:ParenPad";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/coding/patternvariableassignment.html">Checkstyle</a>. */
    public static final String PATTERN_VARIABLE_ASSIGNMENT = "checkstyle:PatternVariableAssignment";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/naming/patternvariablename.html">Checkstyle</a>. */
    public static final String PATTERN_VARIABLE_NAME = "checkstyle:PatternVariableName";

    /**
     * Cf. <a href="https://checkstyle.sourceforge.io/checks/javadoc/prefercodeorsnippetjavadocinlinetag.html">
     * Checkstyle</a>.
     */
    public static final String PREFER_CODE_OR_SNIPPET_JAVADOC_INLINE_TAG =
      "checkstyle:PreferCodeOrSnippetJavadocInlineTag";

    /**
     * Cf. <a href="https://checkstyle.sourceforge.io/checks/javadoc/preferliteraljavadocinlinetag.html">Checkstyle</a>.
     */
    public static final String PREFER_LITERAL_JAVADOC_INLINE_TAG = "checkstyle:PreferLiteralJavadocInlineTag";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/naming/recordcomponentname.html">Checkstyle</a>. */
    public static final String RECORD_COMPONENT_NAME = "checkstyle:RecordComponentName";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/sizes/recordcomponentnumber.html">Checkstyle</a>. */
    public static final String RECORD_COMPONENT_NUMBER = "checkstyle:RecordComponentNumber";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/naming/recordtypeparametername.html">Checkstyle</a>. */
    public static final String RECORD_TYPE_PARAMETER_NAME = "checkstyle:RecordTypeParameterName";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/modifier/redundantmodifier.html">Checkstyle</a>. */
    public static final String REDUNDANT_MODIFIER = "checkstyle:RedundantModifier";

    /**
     * Cf. <a href="https://checkstyle.sourceforge.io/checks/modifier/redundantmodifiercompactsource.html">
     * Checkstyle</a>.
     */
    public static final String REDUNDANT_MODIFIER_COMPACT_SOURCE = "checkstyle:RedundantModifierCompactSource";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/coding/redundantthis.html">Checkstyle</a>. */
    public static final String REDUNDANT_THIS = "checkstyle:RedundantThis";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/regexp/regexp.html">Checkstyle</a>. */
    public static final String REGEXP = "checkstyle:Regexp";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/regexp/regexpmultiline.html">Checkstyle</a>. */
    public static final String REGEXP_MULTILINE = "checkstyle:RegexpMultiline";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/regexp/regexpsingleline.html">Checkstyle</a>. */
    public static final String REGEXP_SINGLELINE = "checkstyle:RegexpSingleline";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/regexp/regexpsinglelinejava.html">Checkstyle</a>. */
    public static final String REGEXP_SINGLELINE_JAVA = "checkstyle:RegexpSinglelineJava";

    /**
     * Cf. <a href="https://checkstyle.sourceforge.io/checks/javadoc/requireemptylinebeforeblocktaggroup.html">
     * Checkstyle</a>.
     */
    public static final String REQUIRE_EMPTY_LINE_BEFORE_BLOCK_TAG_GROUP =
      "checkstyle:RequireEmptyLineBeforeBlockTagGroup";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/coding/requirethis.html">Checkstyle</a>. */
    public static final String REQUIRE_THIS = "checkstyle:RequireThis";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/coding/returncount.html">Checkstyle</a>. */
    public static final String RETURN_COUNT = "checkstyle:ReturnCount";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/blocks/rightcurly.html">Checkstyle</a>. */
    public static final String RIGHT_CURLY = "checkstyle:RightCurly";

    /**
     * Cf. <a href="https://checkstyle.sourceforge.io/checks/design/sealedshouldhavepermitslist.html">Checkstyle</a>.
     */
    public static final String SEALED_SHOULD_HAVE_PERMITS_LIST = "checkstyle:SealedShouldHavePermitsList";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/whitespace/separatorwrap.html">Checkstyle</a>. */
    public static final String SEPARATOR_WRAP = "checkstyle:SeparatorWrap";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/coding/simplifybooleanexpression.html">Checkstyle</a>. */
    public static final String SIMPLIFY_BOOLEAN_EXPRESSION = "checkstyle:SimplifyBooleanExpression";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/coding/simplifybooleanreturn.html">Checkstyle</a>. */
    public static final String SIMPLIFY_BOOLEAN_RETURN = "checkstyle:SimplifyBooleanReturn";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/javadoc/singlelinejavadoc.html">Checkstyle</a>. */
    public static final String SINGLE_LINE_JAVADOC = "checkstyle:SingleLineJavadoc";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/whitespace/singlespaceseparator.html">Checkstyle</a>. */
    public static final String SINGLE_SPACE_SEPARATOR = "checkstyle:SingleSpaceSeparator";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/naming/staticvariablename.html">Checkstyle</a>. */
    public static final String STATIC_VARIABLE_NAME = "checkstyle:StaticVariableName";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/coding/stringliteralequality.html">Checkstyle</a>. */
    public static final String STRING_LITERAL_EQUALITY = "checkstyle:StringLiteralEquality";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/javadoc/summaryjavadoc.html">Checkstyle</a>. */
    public static final String SUMMARY_JAVADOC = "checkstyle:SummaryJavadoc";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/coding/superclone.html">Checkstyle</a>. */
    public static final String SUPER_CLONE = "checkstyle:SuperClone";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/coding/superfinalize.html">Checkstyle</a>. */
    public static final String SUPER_FINALIZE = "checkstyle:SuperFinalize";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/annotation/suppresswarnings.html">Checkstyle</a>. */
    public static final String SUPPRESS_WARNINGS = "checkstyle:SuppressWarnings";

    /**
     * Cf. <a href="https://checkstyle.sourceforge.io/checks/coding/textblockgooglestyleformatting.html">Checkstyle</a>.
     */
    public static final String TEXT_BLOCK_GOOGLE_STYLE_FORMATTING = "checkstyle:TextBlockGoogleStyleFormatting";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/design/throwscount.html">Checkstyle</a>. */
    public static final String THROWS_COUNT = "checkstyle:ThrowsCount";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/misc/todocomment.html">Checkstyle</a>. */
    public static final String TODO_COMMENT = "checkstyle:TodoComment";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/misc/trailingcomment.html">Checkstyle</a>. */
    public static final String TRAILING_COMMENT = "checkstyle:TrailingComment";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/whitespace/typecastparenpad.html">Checkstyle</a>. */
    public static final String TYPECAST_PAREN_PAD = "checkstyle:TypecastParenPad";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/whitespace/typebodypadding.html">Checkstyle</a>. */
    public static final String TYPE_BODY_PADDING = "checkstyle:TypeBodyPadding";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/naming/typename.html">Checkstyle</a>. */
    public static final String TYPE_NAME = "checkstyle:TypeName";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/misc/uncommentedmain.html">Checkstyle</a>. */
    public static final String UNCOMMENTED_MAIN = "checkstyle:UncommentedMain";

    /**
     * Cf. <a href="https://checkstyle.sourceforge.io/checks/imports/unnecessaryfullyqualifiedtype.html">Checkstyle</a>.
     */
    public static final String UNNECESSARY_FULLY_QUALIFIED_TYPE = "checkstyle:UnnecessaryFullyQualifiedType";

    /**
     * Cf. <a href="https://checkstyle.sourceforge.io/checks/coding/unnecessarynullcheckwithinstanceof.html">
     * Checkstyle</a>.
     */
    public static final String UNNECESSARY_NULL_CHECK_WITH_INSTANCE_OF =
      "checkstyle:UnnecessaryNullCheckWithInstanceOf";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/coding/unnecessaryparentheses.html">Checkstyle</a>. */
    public static final String UNNECESSARY_PARENTHESES = "checkstyle:UnnecessaryParentheses";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/coding/unnecessarypermitsclause.html">Checkstyle</a>. */
    public static final String UNNECESSARY_PERMITS_CLAUSE = "checkstyle:UnnecessaryPermitsClause";

    /**
     * Cf. <a href="https://checkstyle.sourceforge.io/checks/coding/unnecessarysemicolonafteroutertypedeclaration.html">
     * Checkstyle</a>.
     */
    public static final String UNNECESSARY_SEMICOLON_AFTER_OUTER_TYPE_DECL =
      "checkstyle:UnnecessarySemicolonAfterOuterTypeDeclaration";

    /**
     * Cf. <a
     * href="https://checkstyle.sourceforge.io/checks/coding/unnecessarysemicolonaftertypememberdeclaration.html">
     * Checkstyle</a>.
     */
    public static final String UNNECESSARY_SEMICOLON_AFTER_TYPE_MEMBER_DECL =
      "checkstyle:UnnecessarySemicolonAfterTypeMemberDeclaration";

    /**
     * Cf. <a href="https://checkstyle.sourceforge.io/checks/coding/unnecessarysemicoloninenumeration.html">
     * Checkstyle</a>.
     */
    public static final String UNNECESSARY_SEMICOLON_IN_ENUMERATION = "checkstyle:UnnecessarySemicolonInEnumeration";

    /**
     * Cf. <a href="https://checkstyle.sourceforge.io/checks/coding/unnecessarysemicolonintrywithresources.html">
     * Checkstyle</a>.
     */
    public static final String UNNECESSARY_SEMICOLON_IN_TRY_WITH_RESOURCES =
      "checkstyle:UnnecessarySemicolonInTryWithResources";

    /**
     * Cf. <a href="https://checkstyle.sourceforge.io/checks/coding/unnecessarytypeargumentswithrecordpattern.html">
     * Checkstyle</a>.
     */
    public static final String UNNECESSARY_TYPE_ARGS_WITH_RECORD_PATTERN =
      "checkstyle:UnnecessaryTypeArgumentsWithRecordPattern";

    /**
     * Cf. <a href="https://checkstyle.sourceforge.io/checks/coding/unusedcatchparametershouldbeunnamed.html">
     * Checkstyle</a>.
     */
    public static final String UNUSED_CATCH_PARAM_SHOULD_BE_UNNAMED = "checkstyle:UnusedCatchParameterShouldBeUnnamed";

    /**
     * Cf. <a href="https://checkstyle.sourceforge.io/checks/coding/unusedlambdaparametershouldbeunnamed.html">
     * Checkstyle</a>.
     */
    public static final String UNUSED_LAMBDA_PARAM_SHOULD_BE_UNNAMED =
      "checkstyle:UnusedLambdaParameterShouldBeUnnamed";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/coding/unusedlocalvariable.html">Checkstyle</a>. */
    public static final String UNUSED_LOCAL_VARIABLE = "checkstyle:UnusedLocalVariable";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/coding/unusedprivatefield.html">Checkstyle</a>. */
    public static final String UNUSED_PRIVATE_FIELD = "checkstyle:UnusedPrivateField";

    /**
     * Cf. <a href="https://checkstyle.sourceforge.io/checks/coding/unusedtryresourceshouldbeunnamed.html">
     * Checkstyle</a>.
     */
    public static final String UNUSED_TRY_RESOURCE_SHOULD_BE_UNNAMED = "checkstyle:UnusedTryResourceShouldBeUnnamed";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/misc/upperell.html">Checkstyle</a>. */
    public static final String UPPER_ELL = "checkstyle:UpperEll";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/coding/useenhancedswitch.html">Checkstyle</a>. */
    public static final String USE_ENHANCED_SWITCH = "checkstyle:UseEnhancedSwitch";

    /**
     * Cf. <a href="https://checkstyle.sourceforge.io/checks/coding/variabledeclarationusagedistance.html">
     * Checkstyle</a>.
     */
    public static final String VAR_DECL_USAGE_DISTANCE = "checkstyle:VariableDeclarationUsageDistance";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/design/visibilitymodifier.html">Checkstyle</a>. */
    public static final String VISIBILITY_MODIFIER = "checkstyle:VisibilityModifier";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/coding/whenshouldbeused.html">Checkstyle</a>. */
    public static final String WHEN_SHOULD_BE_USED = "checkstyle:WhenShouldBeUsed";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/whitespace/whitespaceafter.html">Checkstyle</a>. */
    public static final String WHITESPACE_AFTER = "checkstyle:WhitespaceAfter";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/whitespace/whitespacearound.html">Checkstyle</a>. */
    public static final String WHITESPACE_AROUND = "checkstyle:WhitespaceAround";

    /**
     * Cf. <a href="https://checkstyle.sourceforge.io/checks/whitespace/whitespacebeforeemptybody.html">Checkstyle</a>.
     */
    public static final String WHITESPACE_BEFORE_EMPTY_BODY = "checkstyle:WhitespaceBeforeEmptyBody";

    /** Cf. <a href="https://checkstyle.sourceforge.io/checks/javadoc/writetag.html">Checkstyle</a>. */
    public static final String WRITE_TAG = "checkstyle:WriteTag";

    /**
     * Creates a new Checkstyle warnings class.
     */
    private Checkstyle() {
        // This is intentionally left empty.
    }

}
